package com.nthn.tourflowbackend.modules.location.mapper;

import com.nthn.tourflowbackend.modules.location.dto.ProvinceCreateRequest;
import com.nthn.tourflowbackend.modules.location.dto.ProvinceResponse;
import com.nthn.tourflowbackend.modules.location.dto.ProvinceUpdateRequest;
import com.nthn.tourflowbackend.modules.location.entity.ProvinceEntity;
import com.nthn.tourflowbackend.modules.location.model.Province;
import java.util.List;
import org.mapstruct.*;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ProvinceMapper {

  @Mapping(target = "id", ignore = true)
  ProvinceEntity toEntity(ProvinceCreateRequest request);

  @Mapping(
      target = "createdAt",
      expression = "java(province.getCreatedDate().orElse(null))")
  @Mapping(
      target = "lastModifiedAt",
      expression = "java(province.getLastModifiedDate().orElse(null))")
  ProvinceResponse toResponse(Province province);

  List<ProvinceResponse> toResponseList(List<Province> provinces);

  @Mapping(target = "id", ignore = true)
  void updateEntity(
      ProvinceUpdateRequest request, @MappingTarget ProvinceEntity entity);
}
