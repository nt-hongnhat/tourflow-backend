package com.nthn.tourflowbackend.modules.profile.repository;

import com.nthn.tourflowbackend.modules.profile.model.Employee;
import java.util.List;
import java.util.Optional;

public interface EmployeeRepository {

  void deleteById(Integer id);

  List<Employee> findAll();

  Optional<Employee> findByAccountId(Integer accountId);

  Optional<Employee> findById(Integer id);

  Optional<Employee> findByPhone(String phone);

  Employee save(Employee employee);
}
