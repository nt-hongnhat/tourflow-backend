package com.nthn.tourflowbackend.modules.profile.service.impl;

import com.nthn.tourflowbackend.common.constant.message.IamMessageCode;
import com.nthn.tourflowbackend.common.constant.message.ProfileMessageCode;
import com.nthn.tourflowbackend.common.exception.ConflictException;
import com.nthn.tourflowbackend.common.exception.ForbiddenOperationException;
import com.nthn.tourflowbackend.common.exception.ResourceNotFoundException;
import com.nthn.tourflowbackend.modules.iam.model.Account;
import com.nthn.tourflowbackend.modules.iam.repository.AccountRepository;
import com.nthn.tourflowbackend.modules.profile.dto.CustomerCreateRequest;
import com.nthn.tourflowbackend.modules.profile.dto.CustomerResponse;
import com.nthn.tourflowbackend.modules.profile.dto.CustomerUpdateRequest;
import com.nthn.tourflowbackend.modules.profile.entity.CustomerEntity;
import com.nthn.tourflowbackend.modules.profile.mapper.CustomerMapper;
import com.nthn.tourflowbackend.modules.profile.model.Customer;
import com.nthn.tourflowbackend.modules.profile.repository.CustomerRepository;
import com.nthn.tourflowbackend.modules.profile.service.CustomerService;
import java.util.Objects;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Implements customer operations and account ownership validation. */
@Slf4j
@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

  private final AccountRepository accountRepository;
  private final CustomerMapper customerMapper;
  private final CustomerRepository customerRepository;

  @Override
  @Transactional
  public CustomerResponse createCustomer(
      final @NonNull CustomerCreateRequest request) {
    final Account account = requireAccount(request.accountId());
    ensureCustomerAccountAvailable(request.accountId(), null);
    ensureCustomerUniqueFields(request.phone(), request.idCard(), null);
    final CustomerEntity customer = customerMapper.toEntity(request);
    customer.setAccount(account);
    final Customer saved = customerRepository.save(customer);
    log.info(
        "Created Customer id={} accountId={}",
        saved.getId(),
        request.accountId());
    return customerMapper.toResponse(saved);
  }

  @Override
  @Transactional
  public void deleteCustomer(final Integer id) {
    final CustomerEntity customer = (CustomerEntity) requireCustomer(id);
    customer.setDeleted(true);
    customerRepository.save(customer);
    log.info("Soft deleted Customer id={}", id);
  }

  @Override
  @Transactional(readOnly = true)
  public CustomerResponse getCustomer(final Integer id) {
    return customerMapper.toResponse(requireCustomer(id));
  }

  @Override
  @Transactional(readOnly = true)
  public Page<CustomerResponse> getCustomers(
      final String name,
      final String phone,
      final Integer accountId,
      final Boolean active,
      final @NonNull Pageable pageable) {
    log.debug(
        "Searching customers page={} size={}",
        pageable.getPageNumber(),
        pageable.getPageSize());
    return customerRepository
        .search(
            normalizeFilter(name),
            normalizeFilter(phone),
            accountId,
            active,
            pageable)
        .map(customerMapper::toResponse);
  }

  @Override
  @Transactional(readOnly = true)
  public CustomerResponse getOwnCustomer(final Integer accountId) {
    return customerMapper.toResponse(requireCustomerByAccountId(accountId));
  }

  @Override
  @Transactional
  public CustomerResponse updateCustomer(
      final Integer id, final @NonNull CustomerUpdateRequest request) {
    final CustomerEntity customer = (CustomerEntity) requireCustomer(id);
    final Account account = requireAccount(request.accountId());
    ensureCustomerAccountAvailable(request.accountId(), id);
    ensureCustomerUniqueFields(request.phone(), request.idCard(), id);
    customerMapper.updateEntity(request, customer);
    customer.setAccount(account);
    final Customer saved = customerRepository.save(customer);
    log.info("Updated Customer id={}", saved.getId());
    return customerMapper.toResponse(saved);
  }

  @Override
  @Transactional
  public CustomerResponse updateOwnCustomer(
      final Integer accountId, final @NonNull CustomerUpdateRequest request) {
    if (!Objects.equals(accountId, request.accountId())) {
      log.warn("Customer update rejected because ownership cannot change");
      throw new ForbiddenOperationException(IamMessageCode.FORBIDDEN);
    }
    final Customer ownProfile = requireCustomerByAccountId(accountId);
    return updateCustomer(ownProfile.getId(), request);
  }

  private void ensureCustomerAccountAvailable(
      final Integer accountId, final Integer currentId) {
    if (customerRepository.existsByAccountIdOnAnotherRowIncludingDeleted(
        accountId, currentId)) {
      log.warn("Customer operation rejected due to duplicate account mapping");
      throw new ConflictException(ProfileMessageCode.DUPLICATE_ACCOUNT_PROFILE);
    }
  }

  private void ensureCustomerUniqueFields(
      final String phone, final String idCard, final Integer currentId) {
    if (hasText(phone)
        && (null == currentId
            ? customerRepository.existsByPhone(phone)
            : customerRepository.existsByPhoneAndIdNot(phone, currentId))) {
      log.warn("Customer operation rejected due to duplicate phone number");
      throw new ConflictException(ProfileMessageCode.DUPLICATE_PHONE);
    }
    if (hasText(idCard)
        && (null == currentId
            ? customerRepository.existsByIdCard(idCard)
            : customerRepository.existsByIdCardAndIdNot(idCard, currentId))) {
      log.warn("Customer operation rejected due to duplicate ID card");
      throw new ConflictException(ProfileMessageCode.DUPLICATE_ID_CARD);
    }
  }

  @NonNull
  private Account requireAccount(final Integer accountId) {
    if (null == accountId) {
      throw new ResourceNotFoundException(IamMessageCode.ACCOUNT_NOT_FOUND);
    }
    return accountRepository
        .findById(accountId)
        .orElseThrow(() ->
            new ResourceNotFoundException(IamMessageCode.ACCOUNT_NOT_FOUND));
  }

  private @NonNull Customer requireCustomer(final Integer id) {
    return customerRepository
        .findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(
                ProfileMessageCode.CUSTOMER_NOT_FOUND));
  }

  private @NonNull Customer requireCustomerByAccountId(
      final Integer accountId) {
    return customerRepository
        .findByAccountId(accountId)
        .orElseThrow(() ->
            new ResourceNotFoundException(
                ProfileMessageCode.CUSTOMER_NOT_FOUND));
  }

  private static boolean hasText(final String value) {
    return null != value && !value.isBlank();
  }

  private static @Nullable String normalizeFilter(final String value) {
    return hasText(value) ? value.strip() : null;
  }
}
