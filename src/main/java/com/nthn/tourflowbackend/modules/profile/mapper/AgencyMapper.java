package com.nthn.tourflowbackend.modules.profile.mapper;

import com.nthn.tourflowbackend.modules.profile.dto.AgencyCreateRequest;
import com.nthn.tourflowbackend.modules.profile.dto.AgencyResponse;
import com.nthn.tourflowbackend.modules.profile.dto.AgencyUpdateRequest;
import com.nthn.tourflowbackend.modules.profile.entity.AgencyEntity;
import com.nthn.tourflowbackend.modules.profile.model.Agency;
import java.util.List;
import org.mapstruct.*;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AgencyMapper {

  @Mapping(target = "id", ignore = true)
  AgencyEntity toEntity(AgencyCreateRequest request);

  @Mapping(
      target = "createdAt",
      expression = "java(agency.getCreatedDate().orElse(null))")
  @Mapping(
      target = "lastModifiedAt",
      expression = "java(agency.getLastModifiedDate().orElse(null))")
  AgencyResponse toResponse(Agency agency);

  List<AgencyResponse> toResponseList(List<Agency> agencies);

  @Mapping(target = "id", ignore = true)
  void updateEntity(
      AgencyUpdateRequest request, @MappingTarget AgencyEntity entity);
}
