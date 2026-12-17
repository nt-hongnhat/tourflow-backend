package com.nthn.tourflowbackend.modules.tour.mapper;

import com.nthn.tourflowbackend.modules.location.model.Place;
import com.nthn.tourflowbackend.modules.tour.dto.TourCreateRequest;
import com.nthn.tourflowbackend.modules.tour.dto.TourResponse;
import com.nthn.tourflowbackend.modules.tour.dto.TourUpdateRequest;
import com.nthn.tourflowbackend.modules.tour.entity.TourEntity;
import com.nthn.tourflowbackend.modules.tour.model.Tour;
import com.nthn.tourflowbackend.modules.tour.model.TourGroup;
import java.util.List;
import java.util.Optional;
import org.mapstruct.*;
import org.springframework.data.domain.Persistable;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TourMapper {

  default Integer placeId(final Place place) {
    return Optional.ofNullable(place).map(Persistable::getId).orElse(null);
  }

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "tourGroup", ignore = true)
  @Mapping(target = "departurePlace", ignore = true)
  @Mapping(target = "destinationPlace", ignore = true)
  TourEntity toEntity(TourCreateRequest request);

  @Mapping(
      target = "tourGroupId",
      expression = "java(tourGroupId(tour.getTourGroup()))")
  @Mapping(
      target = "departurePlaceId",
      expression = "java(placeId(tour.getDeparturePlace()))")
  @Mapping(
      target = "destinationPlaceId",
      expression = "java(placeId(tour.getDestinationPlace()))")
  @Mapping(
      target = "createdAt",
      expression = "java(tour.getCreatedDate().orElse(null))")
  @Mapping(
      target = "lastModifiedAt",
      expression = "java(tour.getLastModifiedDate().orElse(null))")
  TourResponse toResponse(Tour tour);

  List<TourResponse> toResponseList(List<Tour> tours);

  default Integer tourGroupId(final TourGroup tourGroup) {
    return Optional.ofNullable(tourGroup).map(Persistable::getId).orElse(null);
  }

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "tourGroup", ignore = true)
  @Mapping(target = "departurePlace", ignore = true)
  @Mapping(target = "destinationPlace", ignore = true)
  void updateEntity(
      TourUpdateRequest request, @MappingTarget TourEntity entity);
}
