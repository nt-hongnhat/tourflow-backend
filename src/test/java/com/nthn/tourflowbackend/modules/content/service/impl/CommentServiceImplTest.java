package com.nthn.tourflowbackend.modules.content.service.impl;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.nthn.tourflowbackend.common.exception.ForbiddenOperationException;
import com.nthn.tourflowbackend.modules.content.entity.CommentEntity;
import com.nthn.tourflowbackend.modules.content.mapper.CommentMapper;
import com.nthn.tourflowbackend.modules.content.repository.CommentRepository;
import com.nthn.tourflowbackend.modules.content.repository.NewsRepository;
import com.nthn.tourflowbackend.modules.iam.entity.AccountEntity;
import com.nthn.tourflowbackend.modules.iam.repository.AccountRepository;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CommentServiceImplTest {

  @Mock private AccountRepository accountRepository;
  @Mock private CommentMapper commentMapper;
  @Mock private CommentRepository commentRepository;
  @Mock private NewsRepository newsRepository;
  private CommentServiceImpl service;

  @Test
  void deleteCommentRejectsAnotherAccountsCommentWithoutModeration() {
    final CommentEntity comment = new CommentEntity().setId(4);
    comment.setAccount(new AccountEntity().setId(8));
    when(commentRepository.findById(4)).thenReturn(Optional.of(comment));

    assertThrows(
        ForbiddenOperationException.class,
        () -> service.deleteComment(4, 9, false));

    verify(accountRepository, never()).findById(9);
    verify(commentRepository, never()).save(comment);
  }

  @Test
  void moderatorCanSoftDeleteAnotherAccountsComment() {
    final CommentEntity comment = new CommentEntity().setId(4);
    comment.setAccount(new AccountEntity().setId(8));
    when(commentRepository.findById(4)).thenReturn(Optional.of(comment));

    service.deleteComment(4, 9, true);

    assertTrue(comment.isDeleted());
    assertTrue(comment.getDeletedDate().isEmpty());
    assertTrue(comment.getDeletedBy().isEmpty());
    verify(accountRepository, never()).findById(9);
    verify(commentRepository).save(comment);
    verify(commentRepository, never()).deleteById(4);
  }

  @BeforeEach
  void setUp() {
    service =
        new CommentServiceImpl(
            accountRepository,
            commentMapper,
            commentRepository,
            newsRepository);
  }
}
