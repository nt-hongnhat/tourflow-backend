package com.nthn.tourflowbackend.modules.profile.mapper;

import com.nthn.tourflowbackend.modules.iam.model.Account;
import com.nthn.tourflowbackend.modules.profile.dto.EmployeeCreateRequest;
import com.nthn.tourflowbackend.modules.profile.dto.EmployeeResponse;
import com.nthn.tourflowbackend.modules.profile.dto.EmployeeUpdateRequest;
import com.nthn.tourflowbackend.modules.profile.entity.EmployeeEntity;
import com.nthn.tourflowbackend.modules.profile.model.Employee;
import java.util.List;
import java.util.Optional;
import org.mapstruct.*;
import org.springframework.data.domain.Persistable;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EmployeeMapper {

  default Integer accountId(final Account account) {
    return Optional.ofNullable(account).map(Persistable::getId).orElse(null);
  }

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "account", ignore = true)
  EmployeeEntity toEntity(EmployeeCreateRequest request);

  @Mapping(
      target = "accountId",
      expression = "java(accountId(employee.getAccount()))")
  @Mapping(
      target = "createdAt",
      expression = "java(employee.getCreatedDate().orElse(null))")
  @Mapping(
      target = "lastModifiedAt",
      expression = "java(employee.getLastModifiedDate().orElse(null))")
  EmployeeResponse toResponse(Employee employee);

  List<EmployeeResponse> toResponseList(List<Employee> employees);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "account", ignore = true)
  void updateEntity(
      EmployeeUpdateRequest request, @MappingTarget EmployeeEntity entity);
}
