package com.nthn.tourflowbackend.modules.profile.service.impl;

import com.nthn.tourflowbackend.common.constant.message.IamMessageCode;
import com.nthn.tourflowbackend.common.constant.message.ProfileMessageCode;
import com.nthn.tourflowbackend.common.exception.ConflictException;
import com.nthn.tourflowbackend.common.exception.ResourceNotFoundException;
import com.nthn.tourflowbackend.modules.iam.model.Account;
import com.nthn.tourflowbackend.modules.iam.repository.AccountRepository;
import com.nthn.tourflowbackend.modules.profile.dto.EmployeeCreateRequest;
import com.nthn.tourflowbackend.modules.profile.dto.EmployeeResponse;
import com.nthn.tourflowbackend.modules.profile.dto.EmployeeUpdateRequest;
import com.nthn.tourflowbackend.modules.profile.entity.EmployeeEntity;
import com.nthn.tourflowbackend.modules.profile.mapper.EmployeeMapper;
import com.nthn.tourflowbackend.modules.profile.model.Employee;
import com.nthn.tourflowbackend.modules.profile.repository.EmployeeRepository;
import com.nthn.tourflowbackend.modules.profile.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Implements employee operations and account uniqueness validation. */
@Slf4j
@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

  private final AccountRepository accountRepository;
  private final EmployeeMapper employeeMapper;
  private final EmployeeRepository employeeRepository;

  @Override
  @Transactional
  public EmployeeResponse createEmployee(
      final @NonNull EmployeeCreateRequest request) {
    final Account account = requireAccount(request.accountId());
    ensureEmployeeAccountAvailable(request.accountId(), null);
    ensureEmployeeUniqueFields(request.phone(), request.idCard(), null);
    final EmployeeEntity employee = employeeMapper.toEntity(request);
    employee.setAccount(account);
    final Employee saved = employeeRepository.save(employee);
    log.info(
        "Created Employee id={} accountId={}",
        saved.getId(),
        request.accountId());
    return employeeMapper.toResponse(saved);
  }

  @Override
  @Transactional
  public void deleteEmployee(final Integer id) {
    final EmployeeEntity employee = (EmployeeEntity) requireEmployee(id);
    employee.setDeleted(true);
    employeeRepository.save(employee);
    log.info("Soft deleted Employee id={}", id);
  }

  @Override
  @Transactional(readOnly = true)
  public EmployeeResponse getEmployee(final Integer id) {
    return employeeMapper.toResponse(requireEmployee(id));
  }

  @Override
  @Transactional(readOnly = true)
  public Page<EmployeeResponse> getEmployees(
      final String name,
      final String phone,
      final Integer accountId,
      final Boolean active,
      final @NonNull Pageable pageable) {
    log.debug(
        "Searching employees page={} size={}",
        pageable.getPageNumber(),
        pageable.getPageSize());
    return employeeRepository
        .search(
            normalizeFilter(name),
            normalizeFilter(phone),
            accountId,
            active,
            pageable)
        .map(employeeMapper::toResponse);
  }

  @Override
  @Transactional
  public EmployeeResponse updateEmployee(
      final Integer id, final @NonNull EmployeeUpdateRequest request) {
    final EmployeeEntity employee = (EmployeeEntity) requireEmployee(id);
    final Account account = requireAccount(request.accountId());
    ensureEmployeeAccountAvailable(request.accountId(), id);
    ensureEmployeeUniqueFields(request.phone(), request.idCard(), id);
    employeeMapper.updateEntity(request, employee);
    employee.setAccount(account);
    final Employee saved = employeeRepository.save(employee);
    log.info("Updated Employee id={}", saved.getId());
    return employeeMapper.toResponse(saved);
  }

  private void ensureEmployeeAccountAvailable(
      final Integer accountId, final Integer currentId) {
    if (employeeRepository.existsByAccountIdOnAnotherRowIncludingDeleted(
        accountId, currentId)) {
      log.warn("Employee operation rejected due to duplicate account mapping");
      throw new ConflictException(ProfileMessageCode.DUPLICATE_ACCOUNT_PROFILE);
    }
  }

  private void ensureEmployeeUniqueFields(
      final String phone, final String idCard, final Integer currentId) {
    if (hasText(phone)
        && (null == currentId
            ? employeeRepository.existsByPhone(phone)
            : employeeRepository.existsByPhoneAndIdNot(phone, currentId))) {
      log.warn("Employee operation rejected due to duplicate phone number");
      throw new ConflictException(ProfileMessageCode.DUPLICATE_PHONE);
    }
    if (hasText(idCard)
        && (null == currentId
            ? employeeRepository.existsByIdCard(idCard)
            : employeeRepository.existsByIdCardAndIdNot(idCard, currentId))) {
      log.warn("Employee operation rejected due to duplicate ID card");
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

  private @NonNull Employee requireEmployee(final Integer id) {
    return employeeRepository
        .findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(
                ProfileMessageCode.EMPLOYEE_NOT_FOUND));
  }

  private static boolean hasText(final String value) {
    return null != value && !value.isBlank();
  }

  private static @Nullable String normalizeFilter(final String value) {
    return hasText(value) ? value.strip() : null;
  }
}
