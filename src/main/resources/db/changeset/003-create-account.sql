--liquibase formatted sql

--changeset nthn:003-create-account labels:schema,iam context:dev,staging,prod failOnError:true
--comment: Tạo bảng account và bổ sung khóa ngoại audit cho role, permission, account
CREATE TABLE account
(
    id               SERIAL PRIMARY KEY,
    username         VARCHAR(50)              NOT NULL,
    password_hash    VARCHAR(255)             NOT NULL,
    email            VARCHAR(100)             NOT NULL,
    avatar_url       TEXT,
    created_at       TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by       INT,
    last_modified_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_modified_by INT,
    deleted_at       TIMESTAMP WITH TIME ZONE,
    deleted_by       INT
);

CREATE UNIQUE INDEX uk_account_username_active
    ON account (username) WHERE deleted_at IS NULL;

CREATE UNIQUE INDEX uk_account_email_active
    ON account (email) WHERE deleted_at IS NULL;

ALTER TABLE role
    ADD CONSTRAINT fk_role_created_by FOREIGN KEY (created_by) REFERENCES account (id),
    ADD CONSTRAINT fk_role_last_modified_by FOREIGN KEY (last_modified_by) REFERENCES account (id),
    ADD CONSTRAINT fk_role_deleted_by FOREIGN KEY (deleted_by) REFERENCES account (id);

ALTER TABLE permission
    ADD CONSTRAINT fk_permission_created_by FOREIGN KEY (created_by) REFERENCES account (id),
    ADD CONSTRAINT fk_permission_last_modified_by FOREIGN KEY (last_modified_by) REFERENCES account (id),
    ADD CONSTRAINT fk_permission_deleted_by FOREIGN KEY (deleted_by) REFERENCES account (id);

ALTER TABLE account
    ADD CONSTRAINT fk_account_created_by FOREIGN KEY (created_by) REFERENCES account (id),
    ADD CONSTRAINT fk_account_last_modified_by FOREIGN KEY (last_modified_by) REFERENCES account (id),
    ADD CONSTRAINT fk_account_deleted_by FOREIGN KEY (deleted_by) REFERENCES account (id);
--rollback ALTER TABLE account DROP CONSTRAINT IF EXISTS fk_account_deleted_by, DROP CONSTRAINT IF EXISTS fk_account_last_modified_by, DROP CONSTRAINT IF EXISTS fk_account_created_by; ALTER TABLE permission DROP CONSTRAINT IF EXISTS fk_permission_deleted_by, DROP CONSTRAINT IF EXISTS fk_permission_last_modified_by, DROP CONSTRAINT IF EXISTS fk_permission_created_by; ALTER TABLE role DROP CONSTRAINT IF EXISTS fk_role_deleted_by, DROP CONSTRAINT IF EXISTS fk_role_last_modified_by, DROP CONSTRAINT IF EXISTS fk_role_created_by; DROP TABLE IF EXISTS account;