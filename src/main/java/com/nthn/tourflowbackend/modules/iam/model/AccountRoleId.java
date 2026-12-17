package com.nthn.tourflowbackend.modules.iam.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;

@Embeddable
public record AccountRoleId(
    @Column(name = "account_id", nullable = false) Integer accountId,
    @Column(name = "role_id", nullable = false) Integer roleId)
    implements Serializable {}
