package com.nthn.tourflowbackend.modules.iam.mapper;

import com.nthn.tourflowbackend.modules.iam.dto.RolePermissionCreateRequest;
import com.nthn.tourflowbackend.modules.iam.dto.RolePermissionResponse;
import com.nthn.tourflowbackend.modules.iam.dto.RolePermissionUpdateRequest;
import com.nthn.tourflowbackend.modules.iam.entity.RolePermissionEntity;
import com.nthn.tourflowbackend.modules.iam.model.RolePermission;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface RolePermissionMapper {

  @Mapping(target = "permission", ignore = true)
  @Mapping(target = "role", ignore = true)
  @Mapping(
      target = "id",
      expression =
          "java(new com.nthn.tourflowbackend.modules.iam.model.RolePermissionId(request.roleId(), request.permissionId()))")
  RolePermissionEntity toEntity(RolePermissionCreateRequest request);

  @Mapping(
      target = "roleId",
      expression =
          "java(rolePermission.getId() == null ? null : rolePermission.getId().roleId())")
  @Mapping(
      target = "permissionId",
      expression =
          "java(rolePermission.getId() == null ? null : rolePermission.getId().permissionId())")
  @Mapping(
      target = "createdAt",
      expression = "java(rolePermission.getCreatedDate().orElse(null))")
  @Mapping(
      target = "lastModifiedAt",
      expression = "java(rolePermission.getLastModifiedDate().orElse(null))")
  RolePermissionResponse toResponse(RolePermission rolePermission);

  List<RolePermissionResponse> toResponseList(
      List<RolePermission> rolePermissions);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "permission", ignore = true)
  @Mapping(target = "role", ignore = true)
  void updateEntity(
      RolePermissionUpdateRequest request,
      @MappingTarget RolePermissionEntity entity);
}
