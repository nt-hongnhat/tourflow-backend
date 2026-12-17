package com.nthn.tourflowbackend.modules.iam.mapper;

import com.nthn.tourflowbackend.modules.iam.dto.RoleCreateRequest;
import com.nthn.tourflowbackend.modules.iam.dto.RoleResponse;
import com.nthn.tourflowbackend.modules.iam.dto.RoleUpdateRequest;
import com.nthn.tourflowbackend.modules.iam.entity.RoleEntity;
import com.nthn.tourflowbackend.modules.iam.model.Role;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface RoleMapper {

  @Mapping(target = "id", ignore = true)
  RoleEntity toEntity(RoleCreateRequest request);

  @Mapping(
      target = "createdAt",
      expression = "java(role.getCreatedDate().orElse(null))")
  @Mapping(
      target = "lastModifiedAt",
      expression = "java(role.getLastModifiedDate().orElse(null))")
  RoleResponse toResponse(Role role);

  List<RoleResponse> toResponseList(List<Role> roles);

  @Mapping(target = "id", ignore = true)
  void updateEntity(
      RoleUpdateRequest request, @MappingTarget RoleEntity entity);
}
