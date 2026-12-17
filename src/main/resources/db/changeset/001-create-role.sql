--liquibase formatted sql

--changeset nthn:001-create-role labels:schema,iam context:dev,staging,prod failOnError:true
--comment: Tạo bảng role (RBAC) kèm audit và soft delete
CREATE TABLE role
(
    id               SERIAL PRIMARY KEY,
    code             VARCHAR(45)              NOT NULL,
    name             VARCHAR(100)             NOT NULL,
    description      TEXT,
    created_at       TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by       INT,
    last_modified_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_modified_by INT,
    deleted_at       TIMESTAMP WITH TIME ZONE,
    deleted_by       INT
);

CREATE UNIQUE INDEX uk_role_code_active
    ON role (code) WHERE deleted_at IS NULL;
--rollback DROP TABLE IF EXISTS role;