package com.nthn.tourflowbackend.modules.iam.mapper;

import com.nthn.tourflowbackend.modules.iam.dto.PermissionCreateRequest;
import com.nthn.tourflowbackend.modules.iam.dto.PermissionResponse;
import com.nthn.tourflowbackend.modules.iam.dto.PermissionUpdateRequest;
import com.nthn.tourflowbackend.modules.iam.entity.PermissionEntity;
import com.nthn.tourflowbackend.modules.iam.model.Permission;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PermissionMapper {

  @Mapping(target = "id", ignore = true)
  PermissionEntity toEntity(PermissionCreateRequest request);

  @Mapping(
      target = "createdAt",
      expression = "java(permission.getCreatedDate().orElse(null))")
  @Mapping(
      target = "lastModifiedAt",
      expression = "java(permission.getLastModifiedDate().orElse(null))")
  PermissionResponse toResponse(Permission permission);

  List<PermissionResponse> toResponseList(List<Permission> permissions);

  @Mapping(target = "id", ignore = true)
  void updateEntity(
      PermissionUpdateRequest request, @MappingTarget PermissionEntity entity);
}
