package com.nthn.tourflowbackend.modules.profile.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;

@Embeddable
public record AgencyEmployeeId(
    @Column(name = "agency_id", nullable = false) Integer agencyId,
    @Column(name = "employee_id", nullable = false) Integer employeeId)
    implements Serializable {}
