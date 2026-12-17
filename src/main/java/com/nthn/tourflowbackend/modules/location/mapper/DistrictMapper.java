package com.nthn.tourflowbackend.modules.location.mapper;

import com.nthn.tourflowbackend.modules.location.dto.DistrictCreateRequest;
import com.nthn.tourflowbackend.modules.location.dto.DistrictResponse;
import com.nthn.tourflowbackend.modules.location.dto.DistrictUpdateRequest;
import com.nthn.tourflowbackend.modules.location.entity.DistrictEntity;
import com.nthn.tourflowbackend.modules.location.model.District;
import com.nthn.tourflowbackend.modules.location.model.Province;
import java.util.List;
import java.util.Optional;
import org.mapstruct.*;
import org.springframework.data.domain.Persistable;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface DistrictMapper {

  default Integer provinceId(final Province province) {
    return Optional.ofNullable(province).map(Persistable::getId).orElse(null);
  }

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "province", ignore = true)
  DistrictEntity toEntity(DistrictCreateRequest request);

  @Mapping(
      target = "provinceId",
      expression = "java(provinceId(district.getProvince()))")
  @Mapping(
      target = "createdAt",
      expression = "java(district.getCreatedDate().orElse(null))")
  @Mapping(
      target = "lastModifiedAt",
      expression = "java(district.getLastModifiedDate().orElse(null))")
  DistrictResponse toResponse(District district);

  List<DistrictResponse> toResponseList(List<District> districts);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "province", ignore = true)
  void updateEntity(
      DistrictUpdateRequest request, @MappingTarget DistrictEntity entity);
}
