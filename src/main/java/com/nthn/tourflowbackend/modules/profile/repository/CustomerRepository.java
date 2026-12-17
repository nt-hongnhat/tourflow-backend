package com.nthn.tourflowbackend.modules.profile.repository;

import com.nthn.tourflowbackend.modules.profile.model.Customer;
import java.util.List;
import java.util.Optional;

public interface CustomerRepository {

  void deleteById(Integer id);

  List<Customer> findAll();

  Optional<Customer> findByAccountId(Integer accountId);

  Optional<Customer> findById(Integer id);

  Optional<Customer> findByPhone(String phone);

  Customer save(Customer customer);
}
