package com.nthn.tourflowbackend.modules.profile.mapper;

import com.nthn.tourflowbackend.modules.profile.dto.AgencyEmployeeCreateRequest;
import com.nthn.tourflowbackend.modules.profile.dto.AgencyEmployeeResponse;
import com.nthn.tourflowbackend.modules.profile.dto.AgencyEmployeeUpdateRequest;
import com.nthn.tourflowbackend.modules.profile.entity.AgencyEmployeeEntity;
import com.nthn.tourflowbackend.modules.profile.model.AgencyEmployee;
import java.util.List;
import org.mapstruct.*;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AgencyEmployeeMapper {

  @Mapping(target = "agency", ignore = true)
  @Mapping(target = "employee", ignore = true)
  @Mapping(
      target = "id",
      expression =
          "java(new com.nthn.tourflowbackend.modules.profile.model.AgencyEmployeeId(request.agencyId(), request.employeeId()))")
  AgencyEmployeeEntity toEntity(AgencyEmployeeCreateRequest request);

  @Mapping(
      target = "agencyId",
      expression =
          "java(agencyEmployee.getId() == null ? null : agencyEmployee.getId().agencyId())")
  @Mapping(
      target = "employeeId",
      expression =
          "java(agencyEmployee.getId() == null ? null : agencyEmployee.getId().employeeId())")
  @Mapping(
      target = "createdAt",
      expression = "java(agencyEmployee.getCreatedDate().orElse(null))")
  @Mapping(
      target = "lastModifiedAt",
      expression = "java(agencyEmployee.getLastModifiedDate().orElse(null))")
  AgencyEmployeeResponse toResponse(AgencyEmployee agencyEmployee);

  List<AgencyEmployeeResponse> toResponseList(
      List<AgencyEmployee> agencyEmployees);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "agency", ignore = true)
  @Mapping(target = "employee", ignore = true)
  void updateEntity(
      AgencyEmployeeUpdateRequest request,
      @MappingTarget AgencyEmployeeEntity entity);
}
