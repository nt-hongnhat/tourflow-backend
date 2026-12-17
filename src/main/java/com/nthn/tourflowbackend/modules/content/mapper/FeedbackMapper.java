package com.nthn.tourflowbackend.modules.content.mapper;

import com.nthn.tourflowbackend.modules.content.dto.FeedbackCreateRequest;
import com.nthn.tourflowbackend.modules.content.dto.FeedbackResponse;
import com.nthn.tourflowbackend.modules.content.dto.FeedbackUpdateRequest;
import com.nthn.tourflowbackend.modules.content.entity.FeedbackEntity;
import com.nthn.tourflowbackend.modules.content.model.Feedback;
import com.nthn.tourflowbackend.modules.iam.model.Account;
import com.nthn.tourflowbackend.modules.tour.model.Tour;
import java.util.List;
import java.util.Optional;
import org.mapstruct.*;
import org.springframework.data.domain.Persistable;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface FeedbackMapper {

  default Integer accountId(final Account account) {
    return Optional.ofNullable(account).map(Persistable::getId).orElse(null);
  }

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "account", ignore = true)
  @Mapping(target = "tour", ignore = true)
  FeedbackEntity toEntity(FeedbackCreateRequest request);

  @Mapping(
      target = "accountId",
      expression = "java(accountId(feedback.getAccount()))")
  @Mapping(target = "tourId", expression = "java(tourId(feedback.getTour()))")
  @Mapping(
      target = "createdAt",
      expression = "java(feedback.getCreatedDate().orElse(null))")
  @Mapping(
      target = "lastModifiedAt",
      expression = "java(feedback.getLastModifiedDate().orElse(null))")
  FeedbackResponse toResponse(Feedback feedback);

  List<FeedbackResponse> toResponseList(List<Feedback> feedbacks);

  default Integer tourId(final Tour tour) {
    return Optional.ofNullable(tour).map(Persistable::getId).orElse(null);
  }

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "account", ignore = true)
  @Mapping(target = "tour", ignore = true)
  void updateEntity(
      FeedbackUpdateRequest request, @MappingTarget FeedbackEntity entity);
}
