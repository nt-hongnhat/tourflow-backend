package com.nthn.tourflowbackend.modules.content.service.impl;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.nthn.tourflowbackend.common.exception.ResourceNotFoundException;
import com.nthn.tourflowbackend.modules.content.dto.NewsImageCreateRequest;
import com.nthn.tourflowbackend.modules.content.entity.NewsImageEntity;
import com.nthn.tourflowbackend.modules.content.mapper.NewsImageMapper;
import com.nthn.tourflowbackend.modules.content.repository.NewsImageRepository;
import com.nthn.tourflowbackend.modules.content.repository.NewsRepository;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class NewsImageServiceImplTest {

  @Mock private NewsImageMapper newsImageMapper;
  @Mock private NewsImageRepository newsImageRepository;
  @Mock private NewsRepository newsRepository;
  private NewsImageServiceImpl service;

  @Test
  void createImageRequiresAnExistingNewsArticle() {
    when(newsRepository.findById(12)).thenReturn(Optional.empty());
    final NewsImageCreateRequest request =
        new NewsImageCreateRequest(12, "https://example.test/image.jpg", 0);

    assertThrows(
        ResourceNotFoundException.class,
        () -> service.createNewsImage(request));

    verify(newsImageRepository, never())
        .save(org.mockito.ArgumentMatchers.any());
  }

  @Test
  void deleteImageMarksItDeletedAndLeavesAuditMetadataToTheListener() {
    final NewsImageEntity image = new NewsImageEntity().setId(5);
    when(newsImageRepository.findById(5)).thenReturn(Optional.of(image));

    service.deleteNewsImage(5);

    assertTrue(image.isDeleted());
    assertTrue(image.getDeletedDate().isEmpty());
    assertTrue(image.getDeletedBy().isEmpty());
    verify(newsImageRepository).save(image);
    verify(newsImageRepository, org.mockito.Mockito.never()).deleteById(5);
  }

  @BeforeEach
  void setUp() {
    service =
        new NewsImageServiceImpl(
            newsImageMapper,
            newsImageRepository,
            newsRepository);
  }
}
