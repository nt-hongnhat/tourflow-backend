package com.nthn.tourflowbackend.modules.content.service.impl;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.nthn.tourflowbackend.common.exception.ForbiddenOperationException;
import com.nthn.tourflowbackend.modules.content.entity.FeedbackEntity;
import com.nthn.tourflowbackend.modules.content.mapper.FeedbackMapper;
import com.nthn.tourflowbackend.modules.content.repository.FeedbackRepository;
import com.nthn.tourflowbackend.modules.iam.entity.AccountEntity;
import com.nthn.tourflowbackend.modules.iam.repository.AccountRepository;
import com.nthn.tourflowbackend.modules.tour.repository.TourRepository;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class FeedbackServiceImplTest {

  @Mock private AccountRepository accountRepository;
  @Mock private FeedbackMapper feedbackMapper;
  @Mock private FeedbackRepository feedbackRepository;
  private FeedbackServiceImpl service;
  @Mock private TourRepository tourRepository;

  @Test
  void deleteFeedbackRejectsAnotherAccountsFeedbackWithoutModeration() {
    final FeedbackEntity feedback = new FeedbackEntity().setId(6);
    feedback.setAccount(new AccountEntity().setId(8));
    when(feedbackRepository.findById(6)).thenReturn(Optional.of(feedback));

    assertThrows(
        ForbiddenOperationException.class,
        () -> service.deleteFeedback(6, 9, false));

    verify(accountRepository, never()).findById(9);
    verify(feedbackRepository, never()).save(feedback);
  }

  @Test
  void moderatorCanSoftDeleteFeedbackWithoutAssigningAuditMetadataInService() {
    final FeedbackEntity feedback = new FeedbackEntity().setId(6);
    feedback.setAccount(new AccountEntity().setId(8));
    when(feedbackRepository.findById(6)).thenReturn(Optional.of(feedback));

    service.deleteFeedback(6, 9, true);

    assertTrue(feedback.isDeleted());
    assertTrue(feedback.getDeletedDate().isEmpty());
    assertTrue(feedback.getDeletedBy().isEmpty());
    verify(accountRepository, never()).findById(9);
    verify(feedbackRepository).save(feedback);
    verify(feedbackRepository, never()).deleteById(6);
  }

  @BeforeEach
  void setUp() {
    service =
        new FeedbackServiceImpl(
            accountRepository,
            feedbackMapper,
            feedbackRepository,
            tourRepository);
  }
}
