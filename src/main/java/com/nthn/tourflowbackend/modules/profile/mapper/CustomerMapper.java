package com.nthn.tourflowbackend.modules.profile.mapper;

import com.nthn.tourflowbackend.modules.iam.model.Account;
import com.nthn.tourflowbackend.modules.profile.dto.CustomerCreateRequest;
import com.nthn.tourflowbackend.modules.profile.dto.CustomerResponse;
import com.nthn.tourflowbackend.modules.profile.dto.CustomerUpdateRequest;
import com.nthn.tourflowbackend.modules.profile.entity.CustomerEntity;
import com.nthn.tourflowbackend.modules.profile.model.Customer;
import java.util.List;
import java.util.Optional;
import org.mapstruct.*;
import org.springframework.data.domain.Persistable;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CustomerMapper {

  default Integer accountId(final Account account) {
    return Optional.ofNullable(account).map(Persistable::getId).orElse(null);
  }

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "account", ignore = true)
  CustomerEntity toEntity(CustomerCreateRequest request);

  @Mapping(
      target = "accountId",
      expression = "java(accountId(customer.getAccount()))")
  @Mapping(
      target = "createdAt",
      expression = "java(customer.getCreatedDate().orElse(null))")
  @Mapping(
      target = "lastModifiedAt",
      expression = "java(customer.getLastModifiedDate().orElse(null))")
  CustomerResponse toResponse(Customer customer);

  List<CustomerResponse> toResponseList(List<Customer> customers);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "account", ignore = true)
  void updateEntity(
      CustomerUpdateRequest request, @MappingTarget CustomerEntity entity);
}
