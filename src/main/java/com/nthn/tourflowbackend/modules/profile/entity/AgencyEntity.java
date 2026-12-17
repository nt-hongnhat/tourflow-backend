package com.nthn.tourflowbackend.modules.profile.entity;

import com.nthn.tourflowbackend.common.audit.BaseAuditEntity;
import com.nthn.tourflowbackend.modules.profile.model.Agency;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "agency")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Accessors(chain = true)
public class AgencyEntity extends BaseAuditEntity<Integer> implements Agency {

  @Column(name = "active", nullable = false)
  private Boolean active;

  @Column(name = "address", length = 255)
  private String address;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;

  @Column(name = "name", length = 100, nullable = false)
  private String name;

  @Column(name = "phone", length = 20)
  private String phone;
}
