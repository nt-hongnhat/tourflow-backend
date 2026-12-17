package com.nthn.tourflowbackend.modules.location.mapper;

import com.nthn.tourflowbackend.modules.location.dto.PlaceImageCreateRequest;
import com.nthn.tourflowbackend.modules.location.dto.PlaceImageResponse;
import com.nthn.tourflowbackend.modules.location.dto.PlaceImageUpdateRequest;
import com.nthn.tourflowbackend.modules.location.entity.PlaceImageEntity;
import com.nthn.tourflowbackend.modules.location.model.Place;
import com.nthn.tourflowbackend.modules.location.model.PlaceImage;
import java.util.List;
import java.util.Optional;
import org.mapstruct.*;
import org.springframework.data.domain.Persistable;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PlaceImageMapper {

  default Integer placeId(final Place place) {
    return Optional.ofNullable(place).map(Persistable::getId).orElse(null);
  }

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "place", ignore = true)
  PlaceImageEntity toEntity(PlaceImageCreateRequest request);

  @Mapping(
      target = "placeId",
      expression = "java(placeId(placeImage.getPlace()))")
  @Mapping(
      target = "createdAt",
      expression = "java(placeImage.getCreatedDate().orElse(null))")
  @Mapping(
      target = "lastModifiedAt",
      expression = "java(placeImage.getLastModifiedDate().orElse(null))")
  PlaceImageResponse toResponse(PlaceImage placeImage);

  List<PlaceImageResponse> toResponseList(List<PlaceImage> placeImages);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "place", ignore = true)
  void updateEntity(
      PlaceImageUpdateRequest request, @MappingTarget PlaceImageEntity entity);
}
