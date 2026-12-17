package com.nthn.tourflowbackend.modules.profile.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;
import java.time.LocalDate;

public interface AgencyEmployee extends CustomAuditable<AgencyEmployeeId> {

  Agency getAgency();

  AgencyEmployee setAgency(Agency agency);

  Employee getEmployee();

  AgencyEmployee setEmployee(Employee employee);

  LocalDate getHireDate();

  AgencyEmployee setHireDate(LocalDate hireDate);
}
