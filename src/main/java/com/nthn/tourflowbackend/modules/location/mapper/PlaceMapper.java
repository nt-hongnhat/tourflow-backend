package com.nthn.tourflowbackend.modules.location.mapper;

import com.nthn.tourflowbackend.modules.location.dto.PlaceCreateRequest;
import com.nthn.tourflowbackend.modules.location.dto.PlaceResponse;
import com.nthn.tourflowbackend.modules.location.dto.PlaceUpdateRequest;
import com.nthn.tourflowbackend.modules.location.entity.PlaceEntity;
import com.nthn.tourflowbackend.modules.location.model.District;
import com.nthn.tourflowbackend.modules.location.model.Place;
import java.util.List;
import java.util.Optional;
import org.mapstruct.*;
import org.springframework.data.domain.Persistable;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PlaceMapper {

  default Integer districtId(final District district) {
    return Optional.ofNullable(district).map(Persistable::getId).orElse(null);
  }

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "district", ignore = true)
  PlaceEntity toEntity(PlaceCreateRequest request);

  @Mapping(
      target = "districtId",
      expression = "java(districtId(place.getDistrict()))")
  @Mapping(
      target = "createdAt",
      expression = "java(place.getCreatedDate().orElse(null))")
  @Mapping(
      target = "lastModifiedAt",
      expression = "java(place.getLastModifiedDate().orElse(null))")
  PlaceResponse toResponse(Place place);

  List<PlaceResponse> toResponseList(List<Place> places);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "district", ignore = true)
  void updateEntity(
      PlaceUpdateRequest request, @MappingTarget PlaceEntity entity);
}
