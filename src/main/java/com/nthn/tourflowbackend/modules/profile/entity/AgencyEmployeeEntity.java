package com.nthn.tourflowbackend.modules.profile.entity;

import com.nthn.tourflowbackend.common.audit.BaseAuditEntity;
import com.nthn.tourflowbackend.modules.profile.model.Agency;
import com.nthn.tourflowbackend.modules.profile.model.AgencyEmployee;
import com.nthn.tourflowbackend.modules.profile.model.AgencyEmployeeId;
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
@Table(name = "agency_employee")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Accessors(chain = true)
public class AgencyEmployeeEntity extends BaseAuditEntity<AgencyEmployeeId>
    implements AgencyEmployee {

  @MapsId("agencyId")
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "agency_id", nullable = false)
  private AgencyEntity agency;

  @MapsId("employeeId")
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "employee_id", nullable = false)
  private EmployeeEntity employee;

  @Column(name = "hire_date", nullable = false)
  private LocalDate hireDate;

  @EmbeddedId private AgencyEmployeeId id;

  @Override
  public AgencyEmployee setAgency(final Agency agency) {
    this.agency = (AgencyEntity) agency;
    return this;
  }

  @Override
  public AgencyEmployee setEmployee(final Employee employee) {
    this.employee = (EmployeeEntity) employee;
    return this;
  }
}
