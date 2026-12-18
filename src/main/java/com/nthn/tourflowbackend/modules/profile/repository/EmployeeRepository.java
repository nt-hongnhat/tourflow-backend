package com.nthn.tourflowbackend.modules.profile.repository;

import com.nthn.tourflowbackend.modules.profile.model.Employee;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface EmployeeRepository {

  void deleteById(Integer id);

  List<Employee> findAll();

  Optional<Employee> findByAccountId(Integer accountId);

  Optional<Employee> findById(Integer id);

  Optional<Employee> findByPhone(String phone);

  /**
   * Checks the physical account mapping, including soft-deleted employee rows.
   *
   * @param accountId account identifier
   * @param currentProfileId profile to exclude during update, or {@code null}
   *     during creation
   * @return whether another row already owns the account mapping
   */
  boolean existsByAccountIdOnAnotherRowIncludingDeleted(
      Integer accountId, Integer currentProfileId);

  boolean existsByIdCard(String idCard);

  boolean existsByIdCardAndIdNot(String idCard, Integer id);

  boolean existsByPhone(String phone);

  boolean existsByPhoneAndIdNot(String phone, Integer id);

  Page<Employee> search(
      String name,
      String phone,
      Integer accountId,
      Boolean active,
      Pageable pageable);

  Employee save(Employee employee);
}
