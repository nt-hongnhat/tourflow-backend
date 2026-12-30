package com.nthn.tourflowbackend.modules.content.controller.v1;

import com.nthn.tourflowbackend.common.audit.AccountPrincipal;
import com.nthn.tourflowbackend.modules.content.controller.NewsController;
import com.nthn.tourflowbackend.modules.content.dto.NewsCreateRequest;
import com.nthn.tourflowbackend.modules.content.dto.NewsResponse;
import com.nthn.tourflowbackend.modules.content.dto.NewsUpdateRequest;
import com.nthn.tourflowbackend.modules.content.service.NewsService;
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

/** Version 1 REST endpoints for news articles. */
@RestController
@RequestMapping("/api/v1/news")
@RequiredArgsConstructor
@Slf4j
public class NewsControllerV1 implements NewsController {

  private final NewsService newsService;

  /** {@inheritDoc} */
  @Override
  @PostMapping
  @PreAuthorize("hasAuthority('news:create')")
  public ResponseEntity<NewsResponse> createNews(
      @Valid @RequestBody final NewsCreateRequest request) {
    log.debug("Creating news article");
    return ResponseEntity.status(HttpStatus.CREATED)
        .body(newsService.createNews(request));
  }

  /** {@inheritDoc} */
  @Override
  @DeleteMapping("/{id}")
  @PreAuthorize("hasAuthority('news:delete')")
  public ResponseEntity<Void> deleteNews(
      @PathVariable final Integer id,
      @AuthenticationPrincipal final AccountPrincipal principal) {
    log.debug("Soft-deleting news article id={}", id);
    newsService.deleteNews(id, principal.accountId());
    return ResponseEntity.noContent().build();
  }

  /** {@inheritDoc} */
  @Override
  @GetMapping("/{id}")
  public NewsResponse getNews(@PathVariable final Integer id) {
    log.debug("Loading news article id={}", id);
    return newsService.getNews(id);
  }

  /** {@inheritDoc} */
  @Override
  @GetMapping
  public Page<NewsResponse> getNews(
      @RequestParam(required = false) final Integer tourGroupId,
      @RequestParam(required = false) final String title,
      @PageableDefault(size = 20, sort = "id") final Pageable pageable) {
    log.debug("Listing active news articles");
    return newsService.getNews(tourGroupId, title, pageable);
  }

  /** {@inheritDoc} */
  @Override
  @PutMapping("/{id}")
  @PreAuthorize("hasAuthority('news:update')")
  public ResponseEntity<NewsResponse> updateNews(
      @PathVariable final Integer id,
      @Valid @RequestBody final NewsUpdateRequest request) {
    log.debug("Updating news article id={}", id);
    return ResponseEntity.ok(newsService.updateNews(id, request));
  }
}
