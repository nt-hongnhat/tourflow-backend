package com.nthn.tourflowbackend.modules.tour.mapper;

import com.nthn.tourflowbackend.modules.tour.dto.TourScheduleCreateRequest;
import com.nthn.tourflowbackend.modules.tour.dto.TourScheduleResponse;
import com.nthn.tourflowbackend.modules.tour.dto.TourScheduleUpdateRequest;
import com.nthn.tourflowbackend.modules.tour.entity.TourScheduleEntity;
import com.nthn.tourflowbackend.modules.tour.model.Tour;
import com.nthn.tourflowbackend.modules.tour.model.TourSchedule;
import java.util.List;
import java.util.Optional;
import org.mapstruct.*;
import org.springframework.data.domain.Persistable;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TourScheduleMapper {

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "tour", ignore = true)
  TourScheduleEntity toEntity(TourScheduleCreateRequest request);

  @Mapping(
      target = "tourId",
      expression = "java(tourId(tourSchedule.getTour()))")
  @Mapping(
      target = "createdAt",
      expression = "java(tourSchedule.getCreatedDate().orElse(null))")
  @Mapping(
      target = "lastModifiedAt",
      expression = "java(tourSchedule.getLastModifiedDate().orElse(null))")
  TourScheduleResponse toResponse(TourSchedule tourSchedule);

  List<TourScheduleResponse> toResponseList(List<TourSchedule> tourSchedules);

  default Integer tourId(final Tour tour) {
    return Optional.ofNullable(tour).map(Persistable::getId).orElse(null);
  }

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "tour", ignore = true)
  void updateEntity(
      TourScheduleUpdateRequest request,
      @MappingTarget TourScheduleEntity entity);
}
