package com.nthn.tourflowbackend.modules.tour.mapper;

import com.nthn.tourflowbackend.modules.tour.dto.TourDestinationCreateRequest;
import com.nthn.tourflowbackend.modules.tour.dto.TourDestinationResponse;
import com.nthn.tourflowbackend.modules.tour.dto.TourDestinationUpdateRequest;
import com.nthn.tourflowbackend.modules.tour.entity.TourDestinationEntity;
import com.nthn.tourflowbackend.modules.tour.model.TourDestination;
import java.util.List;
import org.mapstruct.*;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TourDestinationMapper {

  @Mapping(target = "tour", ignore = true)
  @Mapping(target = "place", ignore = true)
  @Mapping(
      target = "id",
      expression =
          "java(new com.nthn.tourflowbackend.modules.tour.model.TourDestinationId(request.tourId(), request.placeId()))")
  TourDestinationEntity toEntity(TourDestinationCreateRequest request);

  @Mapping(
      target = "tourId",
      expression =
          "java(tourDestination.getId() == null ? null : tourDestination.getId().tourId())")
  @Mapping(
      target = "placeId",
      expression =
          "java(tourDestination.getId() == null ? null : tourDestination.getId().placeId())")
  @Mapping(
      target = "createdAt",
      expression = "java(tourDestination.getCreatedDate().orElse(null))")
  @Mapping(
      target = "lastModifiedAt",
      expression = "java(tourDestination.getLastModifiedDate().orElse(null))")
  TourDestinationResponse toResponse(TourDestination tourDestination);

  List<TourDestinationResponse> toResponseList(
      List<TourDestination> tourDestinations);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "tour", ignore = true)
  @Mapping(target = "place", ignore = true)
  void updateEntity(
      TourDestinationUpdateRequest request,
      @MappingTarget TourDestinationEntity entity);
}
