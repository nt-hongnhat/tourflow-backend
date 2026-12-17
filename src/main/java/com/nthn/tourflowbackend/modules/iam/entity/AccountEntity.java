package com.nthn.tourflowbackend.modules.iam.entity;

import com.nthn.tourflowbackend.common.audit.BaseAuditEntity;
import com.nthn.tourflowbackend.modules.iam.model.Account;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "account")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Accessors(chain = true)
public class AccountEntity extends BaseAuditEntity<Integer> implements Account {

  private String avatarUrl;
  private String email;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;

  private String passwordHash;

  private String username;
}
