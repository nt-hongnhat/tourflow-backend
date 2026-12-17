package com.nthn.tourflowbackend.modules.iam.mapper;

import com.nthn.tourflowbackend.modules.iam.dto.AccountCreateRequest;
import com.nthn.tourflowbackend.modules.iam.dto.AccountResponse;
import com.nthn.tourflowbackend.modules.iam.dto.AccountUpdateRequest;
import com.nthn.tourflowbackend.modules.iam.entity.AccountEntity;
import com.nthn.tourflowbackend.modules.iam.model.Account;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AccountMapper {

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "passwordHash", ignore = true)
  AccountEntity toEntity(AccountCreateRequest request);

  @Mapping(
      target = "createdAt",
      expression = "java(account.getCreatedDate().orElse(null))")
  @Mapping(
      target = "lastModifiedAt",
      expression = "java(account.getLastModifiedDate().orElse(null))")
  AccountResponse toResponse(Account account);

  List<AccountResponse> toResponseList(List<Account> accounts);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "passwordHash", ignore = true)
  void updateEntity(
      AccountUpdateRequest request, @MappingTarget AccountEntity entity);
}
