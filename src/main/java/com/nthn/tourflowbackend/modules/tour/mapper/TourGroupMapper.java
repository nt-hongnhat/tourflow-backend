package com.nthn.tourflowbackend.modules.tour.mapper;

import com.nthn.tourflowbackend.modules.tour.dto.TourGroupCreateRequest;
import com.nthn.tourflowbackend.modules.tour.dto.TourGroupResponse;
import com.nthn.tourflowbackend.modules.tour.dto.TourGroupUpdateRequest;
import com.nthn.tourflowbackend.modules.tour.entity.TourGroupEntity;
import com.nthn.tourflowbackend.modules.tour.model.Category;
import com.nthn.tourflowbackend.modules.tour.model.TourGroup;
import java.util.List;
import java.util.Optional;
import org.mapstruct.*;
import org.springframework.data.domain.Persistable;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TourGroupMapper {

  default Integer categoryId(final Category category) {
    return Optional.ofNullable(category).map(Persistable::getId).orElse(null);
  }

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "category", ignore = true)
  TourGroupEntity toEntity(TourGroupCreateRequest request);

  @Mapping(
      target = "categoryId",
      expression = "java(categoryId(tourGroup.getCategory()))")
  @Mapping(
      target = "createdAt",
      expression = "java(tourGroup.getCreatedDate().orElse(null))")
  @Mapping(
      target = "lastModifiedAt",
      expression = "java(tourGroup.getLastModifiedDate().orElse(null))")
  TourGroupResponse toResponse(TourGroup tourGroup);

  List<TourGroupResponse> toResponseList(List<TourGroup> tourGroups);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "category", ignore = true)
  void updateEntity(
      TourGroupUpdateRequest request, @MappingTarget TourGroupEntity entity);
}
