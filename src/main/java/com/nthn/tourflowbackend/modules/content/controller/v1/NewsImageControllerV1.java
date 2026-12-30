package com.nthn.tourflowbackend.modules.content.controller.v1;

import com.nthn.tourflowbackend.common.audit.AccountPrincipal;
import com.nthn.tourflowbackend.modules.content.controller.NewsImageController;
import com.nthn.tourflowbackend.modules.content.dto.NewsImageCreateRequest;
import com.nthn.tourflowbackend.modules.content.dto.NewsImageResponse;
import com.nthn.tourflowbackend.modules.content.dto.NewsImageUpdateRequest;
import com.nthn.tourflowbackend.modules.content.service.NewsImageService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/** Version 1 REST endpoints for news images. */
@RestController
@RequestMapping("/api/v1/news-images")
@RequiredArgsConstructor
@Slf4j
public class NewsImageControllerV1 implements NewsImageController {

  private final NewsImageService newsImageService;

  /** {@inheritDoc} */
  @Override
  @PostMapping
  @PreAuthorize("hasAuthority('news:create')")
  public ResponseEntity<NewsImageResponse> createNewsImage(
      @Valid @RequestBody final NewsImageCreateRequest request) {
    log.debug("Creating news image newsId={}", request.newsId());
    return ResponseEntity.status(HttpStatus.CREATED)
        .body(newsImageService.createNewsImage(request));
  }

  /** {@inheritDoc} */
  @Override
  @DeleteMapping("/{id}")
  @PreAuthorize("hasAuthority('news:delete')")
  public ResponseEntity<Void> deleteNewsImage(
      @PathVariable final Integer id,
      @AuthenticationPrincipal final AccountPrincipal principal) {
    log.debug("Soft-deleting news image id={}", id);
    newsImageService.deleteNewsImage(id, principal.accountId());
    return ResponseEntity.noContent().build();
  }

  /** {@inheritDoc} */
  @Override
  @GetMapping("/{id}")
  public NewsImageResponse getNewsImage(@PathVariable final Integer id) {
    log.debug("Loading news image id={}", id);
    return newsImageService.getNewsImage(id);
  }

  /** {@inheritDoc} */
  @Override
  @GetMapping
  public Page<NewsImageResponse> getNewsImages(
      @RequestParam final Integer newsId,
      @PageableDefault(size = 20, sort = "id") final Pageable pageable) {
    log.debug("Listing news images newsId={}", newsId);
    return newsImageService.getNewsImages(newsId, pageable);
  }

  /** {@inheritDoc} */
  @Override
  @PutMapping("/{id}")
  @PreAuthorize("hasAuthority('news:update')")
  public ResponseEntity<NewsImageResponse> updateNewsImage(
      @PathVariable final Integer id,
      @Valid @RequestBody final NewsImageUpdateRequest request) {
    log.debug("Updating news image id={}", id);
    return ResponseEntity.ok(newsImageService.updateNewsImage(id, request));
  }
}
