package com.nthn.tourflowbackend.modules.content.mapper;

import com.nthn.tourflowbackend.modules.content.dto.CommentCreateRequest;
import com.nthn.tourflowbackend.modules.content.dto.CommentResponse;
import com.nthn.tourflowbackend.modules.content.dto.CommentUpdateRequest;
import com.nthn.tourflowbackend.modules.content.entity.CommentEntity;
import com.nthn.tourflowbackend.modules.content.model.Comment;
import com.nthn.tourflowbackend.modules.content.model.News;
import com.nthn.tourflowbackend.modules.iam.model.Account;
import java.util.List;
import org.mapstruct.*;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CommentMapper {

  default Integer accountId(final Account account) {
    return null == account ? null : account.getId();
  }

  default Integer newsId(final News news) {
    return null == news ? null : news.getId();
  }

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "account", ignore = true)
  @Mapping(target = "news", ignore = true)
  CommentEntity toEntity(CommentCreateRequest request);

  @Mapping(
      target = "accountId",
      expression = "java(accountId(comment.getAccount()))")
  @Mapping(target = "newsId", expression = "java(newsId(comment.getNews()))")
  @Mapping(
      target = "createdAt",
      expression = "java(comment.getCreatedDate().orElse(null))")
  @Mapping(
      target = "lastModifiedAt",
      expression = "java(comment.getLastModifiedDate().orElse(null))")
  CommentResponse toResponse(Comment comment);

  List<CommentResponse> toResponseList(List<Comment> comments);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "account", ignore = true)
  @Mapping(target = "news", ignore = true)
  void updateEntity(
      CommentUpdateRequest request, @MappingTarget CommentEntity entity);
}
