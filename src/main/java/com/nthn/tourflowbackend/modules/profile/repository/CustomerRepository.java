package com.nthn.tourflowbackend.modules.profile.repository;

import com.nthn.tourflowbackend.modules.profile.model.Customer;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CustomerRepository {

  void deleteById(Integer id);

  /**
   * Checks the physical account mapping, including soft-deleted customer rows.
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

  List<Customer> findAll();

  Optional<Customer> findByAccountId(Integer accountId);

  Optional<Customer> findById(Integer id);

  Optional<Customer> findByPhone(String phone);

  Customer save(Customer customer);

  Page<Customer> search(
      String name,
      String phone,
      Integer accountId,
      Boolean active,
      Pageable pageable);
}
