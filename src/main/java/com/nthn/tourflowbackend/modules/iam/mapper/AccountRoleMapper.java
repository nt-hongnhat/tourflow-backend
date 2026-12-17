package com.nthn.tourflowbackend.modules.iam.mapper;

import com.nthn.tourflowbackend.modules.iam.dto.AccountRoleCreateRequest;
import com.nthn.tourflowbackend.modules.iam.dto.AccountRoleResponse;
import com.nthn.tourflowbackend.modules.iam.dto.AccountRoleUpdateRequest;
import com.nthn.tourflowbackend.modules.iam.entity.AccountRoleEntity;
import com.nthn.tourflowbackend.modules.iam.model.AccountRole;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AccountRoleMapper {

  @Mapping(target = "account", ignore = true)
  @Mapping(target = "role", ignore = true)
  @Mapping(
      target = "id",
      expression =
          "java(new com.nthn.tourflowbackend.modules.iam.model.AccountRoleId(request.accountId(), request.roleId()))")
  @Mapping(
      target = "assignedAt",
      expression =
          "java(request.assignedAt() == null ? java.time.LocalDateTime.now() : request.assignedAt())")
  AccountRoleEntity toEntity(AccountRoleCreateRequest request);

  @Mapping(
      target = "accountId",
      expression =
          "java(accountRole.getId() == null ? null : accountRole.getId().accountId())")
  @Mapping(
      target = "roleId",
      expression =
          "java(accountRole.getId() == null ? null : accountRole.getId().roleId())")
  @Mapping(
      target = "createdAt",
      expression = "java(accountRole.getCreatedDate().orElse(null))")
  @Mapping(
      target = "lastModifiedAt",
      expression = "java(accountRole.getLastModifiedDate().orElse(null))")
  AccountRoleResponse toResponse(AccountRole accountRole);

  List<AccountRoleResponse> toResponseList(List<AccountRole> accountRoles);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "account", ignore = true)
  @Mapping(target = "role", ignore = true)
  void updateEntity(
      AccountRoleUpdateRequest request,
      @MappingTarget AccountRoleEntity entity);
}
