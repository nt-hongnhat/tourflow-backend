package com.nthn.tourflowbackend.modules.profile.repository.impl;

import com.nthn.tourflowbackend.modules.iam.entity.AccountEntity;
import com.nthn.tourflowbackend.modules.profile.entity.CustomerEntity;
import com.nthn.tourflowbackend.modules.profile.model.Customer;
import com.nthn.tourflowbackend.modules.profile.repository.CustomerRepository;
import com.nthn.tourflowbackend.modules.profile.repository.jpa.CustomerJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class CustomerRepositoryImpl implements CustomerRepository {

  private final CustomerJpaRepository jpaRepository;

  @Override
  public void deleteById(final Integer id) {
    jpaRepository.deleteById(id);
  }

  @Override
  public List<Customer> findAll() {
    return jpaRepository.findAll().stream().map(c -> (Customer) c).toList();
  }

  @Override
  public Optional<Customer> findByAccountId(final Integer accountId) {
    return jpaRepository.findByAccount_Id(accountId).map(c -> c);
  }

  @Override
  public Optional<Customer> findById(final Integer id) {
    return jpaRepository.findById(id).map(c -> c);
  }

  @Override
  public Optional<Customer> findByPhone(final String phone) {
    return jpaRepository.findByPhone(phone).map(c -> c);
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
  public Page<Customer> search(
      final String name,
      final String phone,
      final Integer accountId,
      final Boolean active,
      final Pageable pageable) {
    return jpaRepository
        .search(name, phone, accountId, active, pageable)
        .map(c -> (Customer) c);
  }

  @Override
  public Customer save(final Customer customer) {
    return jpaRepository.save(toEntity(customer));
  }

  private static CustomerEntity toEntity(final Customer customer) {
    if (customer instanceof final CustomerEntity entity) {
      return entity;
    }
    final CustomerEntity entity = new CustomerEntity();
    entity.setId(customer.getId());
    if (customer.getAccount() instanceof final AccountEntity acc) {
      entity.setAccount(acc);
    }
    entity.setFullName(customer.getFullName());
    entity.setGender(customer.getGender());
    entity.setIdCard(customer.getIdCard());
    entity.setNationality(customer.getNationality());
    entity.setPhone(customer.getPhone());
    entity.setAddress(customer.getAddress());
    entity.setActive(customer.getActive());
    return entity;
  }
}
