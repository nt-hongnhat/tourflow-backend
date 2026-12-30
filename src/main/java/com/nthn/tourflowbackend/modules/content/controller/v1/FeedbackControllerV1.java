package com.nthn.tourflowbackend.modules.content.controller.v1;

import com.nthn.tourflowbackend.common.audit.AccountPrincipal;
import com.nthn.tourflowbackend.modules.content.controller.FeedbackController;
import com.nthn.tourflowbackend.modules.content.dto.FeedbackCreateRequest;
import com.nthn.tourflowbackend.modules.content.dto.FeedbackResponse;
import com.nthn.tourflowbackend.modules.content.dto.FeedbackUpdateRequest;
import com.nthn.tourflowbackend.modules.content.service.FeedbackService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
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

/** Version 1 REST endpoints for tour feedback. */
@RestController
@RequestMapping("/api/v1/feedbacks")
@RequiredArgsConstructor
@Slf4j
public class FeedbackControllerV1 implements FeedbackController {

  private static final String MODERATE_AUTHORITY = "feedback:moderate";

  private final FeedbackService feedbackService;

  /** {@inheritDoc} */
  @Override
  @PostMapping
  @PreAuthorize("hasAuthority('feedback:create')")
  public ResponseEntity<FeedbackResponse> createFeedback(
      @Valid @RequestBody final FeedbackCreateRequest request,
      @AuthenticationPrincipal final AccountPrincipal principal) {
    log.debug("Creating feedback tourId={}", request.tourId());
    return ResponseEntity.status(HttpStatus.CREATED)
        .body(feedbackService.createFeedback(request, principal.accountId()));
  }

  /** {@inheritDoc} */
  @Override
  @DeleteMapping("/{id}")
  @PreAuthorize(
      "hasAuthority('feedback:delete_own') or hasAuthority('feedback:moderate')")
  public ResponseEntity<Void> deleteFeedback(
      @PathVariable final Integer id,
      @AuthenticationPrincipal final AccountPrincipal principal,
      final Authentication authentication) {
    log.debug("Soft-deleting feedback id={}", id);
    feedbackService.deleteFeedback(
        id, principal.accountId(), hasModeratorAuthority(authentication));
    return ResponseEntity.noContent().build();
  }

  /** {@inheritDoc} */
  @Override
  @GetMapping("/{id}")
  @PreAuthorize(
      "hasAuthority('feedback:read') or hasAuthority('feedback:moderate')")
  public FeedbackResponse getFeedback(@PathVariable final Integer id) {
    log.debug("Loading feedback id={}", id);
    return feedbackService.getFeedback(id);
  }

  /** {@inheritDoc} */
  @Override
  @GetMapping
  @PreAuthorize(
      "hasAuthority('feedback:read') or hasAuthority('feedback:moderate')")
  public Page<FeedbackResponse> getFeedbacks(
      @RequestParam final Integer tourId,
      @PageableDefault(size = 20, sort = "id") final Pageable pageable) {
    log.debug("Listing feedback tourId={}", tourId);
    return feedbackService.getFeedbacks(tourId, pageable);
  }

  /** {@inheritDoc} */
  @Override
  @PutMapping("/{id}")
  @PreAuthorize(
      "hasAuthority('feedback:update_own') or hasAuthority('feedback:moderate')")
  public ResponseEntity<FeedbackResponse> updateFeedback(
      @PathVariable final Integer id,
      @AuthenticationPrincipal final AccountPrincipal principal,
      final Authentication authentication,
      @Valid @RequestBody final FeedbackUpdateRequest request) {
    log.debug("Updating feedback id={}", id);
    return ResponseEntity.ok(
        feedbackService.updateFeedback(
            id,
            request,
            principal.accountId(),
            hasModeratorAuthority(authentication)));
  }

  private static boolean hasModeratorAuthority(
      final Authentication authentication) {
    return authentication.getAuthorities().stream()
        .anyMatch(
            authority -> MODERATE_AUTHORITY.equals(authority.getAuthority()));
  }
}
