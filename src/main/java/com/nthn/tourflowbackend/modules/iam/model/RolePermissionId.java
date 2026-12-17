package com.nthn.tourflowbackend.modules.iam.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;

@Embeddable
public record RolePermissionId(
    @Column(name = "role_id", nullable = false) Integer roleId,
    @Column(name = "permission_id", nullable = false) Integer permissionId)
    implements Serializable {}
