--liquibase formatted sql

--changeset nthn:005-create-account-role labels:schema,iam context:dev,staging,prod failOnError:true
--comment: Tạo bảng nối account_role với khóa chính kép (account_id, role_id)
CREATE TABLE account_role
(
    account_id       INT                      NOT NULL,
    role_id          INT                      NOT NULL,
    assigned_at      TIMESTAMP                NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_at       TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by       INT REFERENCES account (id),
    last_modified_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_modified_by INT REFERENCES account (id),
    deleted_at       TIMESTAMP WITH TIME ZONE,
    deleted_by       INT REFERENCES account (id),
    CONSTRAINT pk_account_role PRIMARY KEY (account_id, role_id),
    CONSTRAINT fk_account_role_account FOREIGN KEY (account_id) REFERENCES account (id),
    CONSTRAINT fk_account_role_role FOREIGN KEY (role_id) REFERENCES role (id)
);

CREATE INDEX idx_account_role_active
    ON account_role (account_id, role_id) WHERE deleted_at IS NULL;
--rollback DROP TABLE IF EXISTS account_role;