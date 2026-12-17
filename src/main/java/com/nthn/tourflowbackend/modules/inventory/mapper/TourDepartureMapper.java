package com.nthn.tourflowbackend.modules.inventory.mapper;

import com.nthn.tourflowbackend.modules.inventory.dto.TourDepartureCreateRequest;
import com.nthn.tourflowbackend.modules.inventory.dto.TourDepartureResponse;
import com.nthn.tourflowbackend.modules.inventory.dto.TourDepartureUpdateRequest;
import com.nthn.tourflowbackend.modules.inventory.entity.TourDepartureEntity;
import com.nthn.tourflowbackend.modules.inventory.model.TourDeparture;
import com.nthn.tourflowbackend.modules.tour.model.Tour;
import java.util.List;
import java.util.Optional;
import org.mapstruct.*;
import org.springframework.data.domain.Persistable;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TourDepartureMapper {

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "tour", ignore = true)
  TourDepartureEntity toEntity(TourDepartureCreateRequest request);

  @Mapping(target = "tourId", expression = "java(tourId(departure.getTour()))")
  @Mapping(
      target = "createdAt",
      expression = "java(departure.getCreatedDate().orElse(null))")
  @Mapping(
      target = "lastModifiedAt",
      expression = "java(departure.getLastModifiedDate().orElse(null))")
  TourDepartureResponse toResponse(TourDeparture departure);

  List<TourDepartureResponse> toResponseList(List<TourDeparture> departures);

  default Integer tourId(final Tour tour) {
    return Optional.ofNullable(tour).map(Persistable::getId).orElse(null);
  }

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "tour", ignore = true)
  void updateEntity(
      TourDepartureUpdateRequest request,
      @MappingTarget TourDepartureEntity entity);
}
