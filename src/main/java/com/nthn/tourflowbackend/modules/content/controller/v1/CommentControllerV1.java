package com.nthn.tourflowbackend.modules.content.controller.v1;

import com.nthn.tourflowbackend.common.audit.AccountPrincipal;
import com.nthn.tourflowbackend.modules.content.controller.CommentController;
import com.nthn.tourflowbackend.modules.content.dto.CommentCreateRequest;
import com.nthn.tourflowbackend.modules.content.dto.CommentResponse;
import com.nthn.tourflowbackend.modules.content.dto.CommentUpdateRequest;
import com.nthn.tourflowbackend.modules.content.service.CommentService;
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

/** Version 1 REST endpoints for news comments. */
@RestController
@RequestMapping("/api/v1/comments")
@RequiredArgsConstructor
@Slf4j
public class CommentControllerV1 implements CommentController {

  private static final String MODERATE_AUTHORITY = "comment:moderate";

  private final CommentService commentService;

  /** {@inheritDoc} */
  @Override
  @PostMapping
  @PreAuthorize("hasAuthority('comment:create')")
  public ResponseEntity<CommentResponse> createComment(
      @Valid @RequestBody final CommentCreateRequest request,
      @AuthenticationPrincipal final AccountPrincipal principal) {
    log.debug("Creating comment newsId={}", request.newsId());
    return ResponseEntity.status(HttpStatus.CREATED)
        .body(commentService.createComment(request, principal.accountId()));
  }

  /** {@inheritDoc} */
  @Override
  @DeleteMapping("/{id}")
  @PreAuthorize(
      "hasAuthority('comment:delete_own') or hasAuthority('comment:moderate')")
  public ResponseEntity<Void> deleteComment(
      @PathVariable final Integer id,
      @AuthenticationPrincipal final AccountPrincipal principal,
      final Authentication authentication) {
    log.debug("Soft-deleting comment id={}", id);
    commentService.deleteComment(
        id, principal.accountId(), hasModeratorAuthority(authentication));
    return ResponseEntity.noContent().build();
  }

  /** {@inheritDoc} */
  @Override
  @GetMapping("/{id}")
  @PreAuthorize(
      "hasAuthority('comment:read') or hasAuthority('comment:moderate')")
  public CommentResponse getComment(@PathVariable final Integer id) {
    log.debug("Loading comment id={}", id);
    return commentService.getComment(id);
  }

  /** {@inheritDoc} */
  @Override
  @GetMapping
  @PreAuthorize(
      "hasAuthority('comment:read') or hasAuthority('comment:moderate')")
  public Page<CommentResponse> getComments(
      @RequestParam final Integer newsId,
      @PageableDefault(size = 20, sort = "id") final Pageable pageable) {
    log.debug("Listing comments newsId={}", newsId);
    return commentService.getComments(newsId, pageable);
  }

  /** {@inheritDoc} */
  @Override
  @PutMapping("/{id}")
  @PreAuthorize(
      "hasAuthority('comment:update_own') or hasAuthority('comment:moderate')")
  public ResponseEntity<CommentResponse> updateComment(
      @PathVariable final Integer id,
      @AuthenticationPrincipal final AccountPrincipal principal,
      final Authentication authentication,
      @Valid @RequestBody final CommentUpdateRequest request) {
    log.debug("Updating comment id={}", id);
    return ResponseEntity.ok(
        commentService.updateComment(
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
