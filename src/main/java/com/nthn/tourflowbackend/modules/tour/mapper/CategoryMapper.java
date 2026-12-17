package com.nthn.tourflowbackend.modules.tour.mapper;

import com.nthn.tourflowbackend.modules.tour.dto.CategoryCreateRequest;
import com.nthn.tourflowbackend.modules.tour.dto.CategoryResponse;
import com.nthn.tourflowbackend.modules.tour.dto.CategoryUpdateRequest;
import com.nthn.tourflowbackend.modules.tour.entity.CategoryEntity;
import com.nthn.tourflowbackend.modules.tour.model.Category;
import java.util.List;
import org.mapstruct.*;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CategoryMapper {

  @Mapping(target = "id", ignore = true)
  CategoryEntity toEntity(CategoryCreateRequest request);

  @Mapping(
      target = "createdAt",
      expression = "java(category.getCreatedDate().orElse(null))")
  @Mapping(
      target = "lastModifiedAt",
      expression = "java(category.getLastModifiedDate().orElse(null))")
  CategoryResponse toResponse(Category category);

  List<CategoryResponse> toResponseList(List<Category> categories);

  @Mapping(target = "id", ignore = true)
  void updateEntity(
      CategoryUpdateRequest request, @MappingTarget CategoryEntity entity);
}
