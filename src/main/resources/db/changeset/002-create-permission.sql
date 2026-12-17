--liquibase formatted sql

--changeset nthn:002-create-permission labels:schema,iam context:dev,staging,prod failOnError:true
--comment: Tạo bảng permission cho mô hình RBAC kèm audit và soft delete
CREATE TABLE permission
(
    id               SERIAL PRIMARY KEY,
    code             VARCHAR(100)             NOT NULL,
    name             VARCHAR(100)             NOT NULL,
    module           VARCHAR(45),
    description      TEXT,
    created_at       TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by       INT,
    last_modified_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_modified_by INT,
    deleted_at       TIMESTAMP WITH TIME ZONE,
    deleted_by       INT
);

CREATE UNIQUE INDEX uk_permission_code_active
    ON permission (code) WHERE deleted_at IS NULL;
--rollback DROP TABLE IF EXISTS permission;