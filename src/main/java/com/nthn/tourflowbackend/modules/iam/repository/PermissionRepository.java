package com.nthn.tourflowbackend.modules.iam.repository;

import com.nthn.tourflowbackend.modules.iam.model.Permission;
import java.util.List;
import java.util.Optional;

public interface PermissionRepository {

  void deleteById(Integer id);

  boolean existsByCode(String code);

  List<Permission> findAll();

  List<Permission> findAllByModule(String module);

  Optional<Permission> findByCode(String code);

  Optional<Permission> findById(Integer id);

  Permission save(Permission permission);
}
