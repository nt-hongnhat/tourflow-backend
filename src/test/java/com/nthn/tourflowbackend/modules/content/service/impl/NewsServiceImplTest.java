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
import com.nthn.tourflowbackend.modules.tour.repository.TourGroupRepository;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class NewsServiceImplTest {

  @Mock private CommentRepository commentRepository;
  @Mock private NewsImageRepository newsImageRepository;
  @Mock private NewsMapper newsMapper;
  @Mock private NewsRepository newsRepository;
  private NewsServiceImpl service;
  @Mock private TourGroupRepository tourGroupRepository;

  @Test
  void deleteNewsMarksDeletedAndLeavesAuditMetadataToListener() {
    final NewsEntity news = new NewsEntity().setId(7);
    when(newsRepository.findById(7)).thenReturn(Optional.of(news));

    service.deleteNews(7);

    assertTrue(news.isDeleted());
    assertTrue(news.getDeletedDate().isEmpty());
    assertTrue(news.getDeletedBy().isEmpty());
    verify(newsRepository).save(news);
    verify(newsRepository, never()).deleteById(7);
  }

  @Test
  void deleteNewsRejectsActiveChildContent() {
    final NewsEntity news = new NewsEntity().setId(7);
    when(newsRepository.findById(7)).thenReturn(Optional.of(news));
    when(commentRepository.existsByNewsId(7)).thenReturn(true);

    assertThrows(ConflictException.class, () -> service.deleteNews(7));

    verify(newsRepository, never()).save(news);
  }

  @BeforeEach
  void setUp() {
    service =
        new NewsServiceImpl(
            commentRepository,
            newsImageRepository,
            newsMapper,
            newsRepository,
            tourGroupRepository);
  }
}
