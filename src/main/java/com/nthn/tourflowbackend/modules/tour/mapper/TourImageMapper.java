package com.nthn.tourflowbackend.modules.tour.mapper;

import com.nthn.tourflowbackend.modules.tour.dto.TourImageCreateRequest;
import com.nthn.tourflowbackend.modules.tour.dto.TourImageResponse;
import com.nthn.tourflowbackend.modules.tour.dto.TourImageUpdateRequest;
import com.nthn.tourflowbackend.modules.tour.entity.TourImageEntity;
import com.nthn.tourflowbackend.modules.tour.model.Tour;
import com.nthn.tourflowbackend.modules.tour.model.TourImage;
import java.util.List;
import java.util.Optional;
import org.mapstruct.*;
import org.springframework.data.domain.Persistable;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TourImageMapper {

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "tour", ignore = true)
  TourImageEntity toEntity(TourImageCreateRequest request);

  @Mapping(target = "tourId", expression = "java(tourId(tourImage.getTour()))")
  @Mapping(
      target = "createdAt",
      expression = "java(tourImage.getCreatedDate().orElse(null))")
  @Mapping(
      target = "lastModifiedAt",
      expression = "java(tourImage.getLastModifiedDate().orElse(null))")
  TourImageResponse toResponse(TourImage tourImage);

  List<TourImageResponse> toResponseList(List<TourImage> tourImages);

  default Integer tourId(final Tour tour) {
    return Optional.ofNullable(tour).map(Persistable::getId).orElse(null);
  }

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "tour", ignore = true)
  void updateEntity(
      TourImageUpdateRequest request, @MappingTarget TourImageEntity entity);
}
