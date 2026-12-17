package com.nthn.tourflowbackend.modules.profile.entity;

import com.nthn.tourflowbackend.common.audit.BaseAuditEntity;
import com.nthn.tourflowbackend.modules.iam.entity.AccountEntity;
import com.nthn.tourflowbackend.modules.iam.model.Account;
import com.nthn.tourflowbackend.modules.profile.model.Employee;
import jakarta.persistence.*;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "employee")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Accessors(chain = true)
public class EmployeeEntity extends BaseAuditEntity<Integer>
    implements Employee {

  @OneToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "account_id", unique = true)
  private AccountEntity account;

  @Column(name = "active", nullable = false)
  private Boolean active;

  @Column(name = "address", length = 255)
  private String address;

  @Column(name = "birth_date")
  private LocalDate birthDate;

  @Column(name = "full_name", length = 100, nullable = false)
  private String fullName;

  @Column(name = "gender", length = 10)
  private String gender;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;

  @Column(name = "id_card", length = 20)
  private String idCard;

  @Column(name = "phone", length = 20)
  private String phone;

  @Override
  public Employee setAccount(final Account account) {
    this.account = (AccountEntity) account;
    return this;
  }
}
