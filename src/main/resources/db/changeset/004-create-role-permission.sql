--liquibase formatted sql

--changeset nthn:004-create-role-permission labels:schema,iam context:dev,staging,prod failOnError:true
--comment: Tạo bảng nối role_permission với khóa chính kép (role_id, permission_id)
CREATE TABLE role_permission
(
    role_id          INT                      NOT NULL,
    permission_id    INT                      NOT NULL,
    created_at       TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by       INT REFERENCES account (id),
    last_modified_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_modified_by INT REFERENCES account (id),
    deleted_at       TIMESTAMP WITH TIME ZONE,
    deleted_by       INT REFERENCES account (id),
    CONSTRAINT pk_role_permission PRIMARY KEY (role_id, permission_id),
    CONSTRAINT fk_role_permission_role FOREIGN KEY (role_id) REFERENCES role (id),
    CONSTRAINT fk_role_permission_permission FOREIGN KEY (permission_id) REFERENCES permission (id)
);

CREATE INDEX idx_role_permission_active
    ON role_permission (role_id, permission_id) WHERE deleted_at IS NULL;
--rollback DROP TABLE IF EXISTS role_permission;