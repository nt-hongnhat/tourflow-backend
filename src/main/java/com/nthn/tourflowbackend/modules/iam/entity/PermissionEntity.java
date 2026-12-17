package com.nthn.tourflowbackend.modules.iam.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.nthn.tourflowbackend.common.audit.BaseAuditEntity;
import com.nthn.tourflowbackend.modules.iam.model.Permission;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.Accessors;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "permission")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Accessors(chain = true)
public class PermissionEntity extends BaseAuditEntity<Integer>
    implements Permission {

  @Column(name = "code", length = 100, nullable = false)
  private String code;

  @Column(name = "description", columnDefinition = "TEXT")
  private String description;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;

  @Column(name = "module", length = 45)
  private String module;

  @Column(name = "name", length = 100, nullable = false)
  private String name;

  @OneToMany(mappedBy = "permission", fetch = FetchType.LAZY)
  @JsonIgnore
  @ToString.Exclude
  @Builder.Default
  private List<RolePermissionEntity> rolePermissions = new ArrayList<>();
}
