package com.nthn.tourflowbackend.modules.content.service.impl;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.nthn.tourflowbackend.common.exception.ConflictException;
import com.nthn.tourflowbackend.modules.content.entity.NewsEntity;
import com.nthn.tourflowbackend.modules.content.mapper.NewsMapper;
import com.nthn.tourflowbackend.modules.content.repository.CommentRepository;
import com.nthn.tourflowbackend.modules.content.repository.NewsImageRepository;
import com.nthn.tourflowbackend.modules.content.repository.NewsRepository;
import com.nthn.tourflowbackend.modules.iam.entity.AccountEntity;
import com.nthn.tourflowbackend.modules.iam.repository.AccountRepository;
import com.nthn.tourflowbackend.modules.tour.repository.TourGroupRepository;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class NewsServiceImplTest {

  @Mock private AccountRepository accountRepository;
  @Mock private CommentRepository commentRepository;
  @Mock private NewsImageRepository newsImageRepository;
  @Mock private NewsMapper newsMapper;
  @Mock private NewsRepository newsRepository;
  private NewsServiceImpl service;
  @Mock private TourGroupRepository tourGroupRepository;

  @Test
  void deleteNewsRejectsActiveChildContent() {
    final NewsEntity news = new NewsEntity().setId(7);
    when(newsRepository.findById(7)).thenReturn(Optional.of(news));
    when(commentRepository.existsByNewsId(7)).thenReturn(true);

    assertThrows(ConflictException.class, () -> service.deleteNews(7, 9));

    verify(newsRepository, never()).save(news);
    verify(accountRepository, never()).findById(9);
  }

  @Test
  void deleteNewsSoftDeletesAndRecordsActor() {
    final NewsEntity news = new NewsEntity().setId(7);
    final AccountEntity actor = new AccountEntity().setId(9);
    when(newsRepository.findById(7)).thenReturn(Optional.of(news));
    when(accountRepository.findById(9)).thenReturn(Optional.of(actor));

    service.deleteNews(7, 9);

    assertTrue(news.isDeleted());
    assertTrue(news.getDeletedDate().isPresent());
    assertTrue(news.getDeletedBy().isPresent());
    verify(newsRepository).save(news);
    verify(newsRepository, never()).deleteById(7);
  }

  @BeforeEach
  void setUp() {
    service =
        new NewsServiceImpl(
            accountRepository,
            commentRepository,
            newsImageRepository,
            newsMapper,
            newsRepository,
            tourGroupRepository);
  }
}
