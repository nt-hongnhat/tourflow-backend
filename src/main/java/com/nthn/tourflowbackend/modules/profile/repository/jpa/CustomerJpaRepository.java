package com.nthn.tourflowbackend.modules.profile.repository.jpa;

import com.nthn.tourflowbackend.modules.profile.entity.CustomerEntity;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CustomerJpaRepository
    extends JpaRepository<CustomerEntity, Integer> {

  Optional<CustomerEntity> findByAccount_Id(Integer accountId);

  Optional<CustomerEntity> findByPhone(String phone);

  /**
   * Performs a physical-table check because the account foreign key is unique
   * even when a profile row has been soft deleted.
   *
   * @param accountId account identifier
   * @param currentProfileId profile identifier to exclude, if updating
   * @return whether another physical row uses the account
   */
  @Query(
      value =
          "SELECT EXISTS (SELECT 1 FROM customer c "
              + "WHERE c.account_id = :accountId "
              + "AND (:currentId IS NULL OR c.id <> :currentId))",
      nativeQuery = true)
  boolean existsByAccountIdOnAnotherRowIncludingDeleted(
      @Param("accountId") Integer accountId,
      @Param("currentId") Integer currentProfileId);

  boolean existsByIdCard(String idCard);

  boolean existsByIdCardAndIdNot(String idCard, Integer id);

  boolean existsByPhone(String phone);

  boolean existsByPhoneAndIdNot(String phone, Integer id);

  @Query(
      "SELECT c FROM CustomerEntity c WHERE "
          + "(:name IS NULL OR LOWER(c.fullName) LIKE LOWER(CONCAT('%', :name, '%'))) AND "
          + "(:phone IS NULL OR c.phone = :phone) AND "
          + "(:accountId IS NULL OR c.account.id = :accountId) AND "
          + "(:active IS NULL OR c.active = :active)")
  Page<CustomerEntity> search(
      @Param("name") String name,
      @Param("phone") String phone,
      @Param("accountId") Integer accountId,
      @Param("active") Boolean active,
      Pageable pageable);
}
