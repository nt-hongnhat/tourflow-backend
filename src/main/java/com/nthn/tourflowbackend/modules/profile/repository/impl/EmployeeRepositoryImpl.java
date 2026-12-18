package com.nthn.tourflowbackend.modules.profile.repository.impl;

import com.nthn.tourflowbackend.modules.iam.entity.AccountEntity;
import com.nthn.tourflowbackend.modules.profile.entity.EmployeeEntity;
import com.nthn.tourflowbackend.modules.profile.model.Employee;
import com.nthn.tourflowbackend.modules.profile.repository.EmployeeRepository;
import com.nthn.tourflowbackend.modules.profile.repository.jpa.EmployeeJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class EmployeeRepositoryImpl implements EmployeeRepository {

  private final EmployeeJpaRepository jpaRepository;

  @Override
  public void deleteById(final Integer id) {
    jpaRepository.deleteById(id);
  }

  @Override
  public List<Employee> findAll() {
    return jpaRepository.findAll().stream().map(e -> (Employee) e).toList();
  }

  @Override
  public Optional<Employee> findByAccountId(final Integer accountId) {
    return jpaRepository.findByAccount_Id(accountId).map(e -> e);
  }

  @Override
  public Optional<Employee> findById(final Integer id) {
    return jpaRepository.findById(id).map(e -> e);
  }

  @Override
  public Optional<Employee> findByPhone(final String phone) {
    return jpaRepository.findByPhone(phone).map(e -> e);
  }

  @Override
  public boolean existsByAccountIdOnAnotherRowIncludingDeleted(
      final Integer accountId, final Integer currentProfileId) {
    return jpaRepository.existsByAccountIdOnAnotherRowIncludingDeleted(
        accountId, currentProfileId);
  }

  @Override
  public boolean existsByIdCard(final String idCard) {
    return jpaRepository.existsByIdCard(idCard);
  }

  @Override
  public boolean existsByIdCardAndIdNot(final String idCard, final Integer id) {
    return jpaRepository.existsByIdCardAndIdNot(idCard, id);
  }

  @Override
  public boolean existsByPhone(final String phone) {
    return jpaRepository.existsByPhone(phone);
  }

  @Override
  public boolean existsByPhoneAndIdNot(final String phone, final Integer id) {
    return jpaRepository.existsByPhoneAndIdNot(phone, id);
  }

  @Override
  public Page<Employee> search(
      final String name,
      final String phone,
      final Integer accountId,
      final Boolean active,
      final Pageable pageable) {
    return jpaRepository
        .search(name, phone, accountId, active, pageable)
        .map(e -> (Employee) e);
  }

  @Override
  public Employee save(final Employee employee) {
    return jpaRepository.save(toEntity(employee));
  }

  private static EmployeeEntity toEntity(final Employee employee) {
    if (employee instanceof final EmployeeEntity entity) {
      return entity;
    }
    final EmployeeEntity entity = new EmployeeEntity();
    entity.setId(employee.getId());
    if (employee.getAccount() instanceof final AccountEntity acc) {
      entity.setAccount(acc);
    }
    entity.setFullName(employee.getFullName());
    entity.setGender(employee.getGender());
    entity.setIdCard(employee.getIdCard());
    entity.setBirthDate(employee.getBirthDate());
    entity.setPhone(employee.getPhone());
    entity.setAddress(employee.getAddress());
    entity.setActive(employee.getActive());
    return entity;
  }
}
