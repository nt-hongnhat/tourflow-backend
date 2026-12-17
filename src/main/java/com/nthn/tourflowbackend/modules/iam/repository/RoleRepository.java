package com.nthn.tourflowbackend.modules.iam.repository;

import com.nthn.tourflowbackend.modules.iam.model.Role;
import java.util.List;
import java.util.Optional;

public interface RoleRepository {

  void deleteById(Integer id);

  boolean existsByCode(String code);

  List<Role> findAll();

  Optional<Role> findByCode(String code);

  Optional<Role> findById(Integer id);

  Role save(Role role);
}
