--liquibase formatted sql

--changeset nthn:006-create-customer-employee-agency labels:schema,profile context:dev,staging,prod failOnError:true
--comment: Tạo bảng customer, employee, agency và bảng nối agency_employee (khóa kép)
CREATE TABLE customer
(
    id               SERIAL PRIMARY KEY,
    account_id       INT UNIQUE REFERENCES account (id),
    full_name        VARCHAR(100)             NOT NULL,
    gender           VARCHAR(10),
    id_card          VARCHAR(20),
    nationality      VARCHAR(45),
    phone            VARCHAR(20),
    address          VARCHAR(255),
    active           BOOLEAN                  NOT NULL DEFAULT TRUE,
    created_at       TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by       INT REFERENCES account (id),
    last_modified_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_modified_by INT REFERENCES account (id),
    deleted_at       TIMESTAMP WITH TIME ZONE,
    deleted_by       INT REFERENCES account (id)
);

CREATE TABLE employee
(
    id               SERIAL PRIMARY KEY,
    account_id       INT UNIQUE REFERENCES account (id),
    full_name        VARCHAR(100)             NOT NULL,
    gender           VARCHAR(10),
    id_card          VARCHAR(20),
    birth_date       DATE,
    phone            VARCHAR(20),
    address          VARCHAR(255),
    active           BOOLEAN                  NOT NULL DEFAULT TRUE,
    created_at       TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by       INT REFERENCES account (id),
    last_modified_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_modified_by INT REFERENCES account (id),
    deleted_at       TIMESTAMP WITH TIME ZONE,
    deleted_by       INT REFERENCES account (id)
);

CREATE TABLE agency
(
    id               SERIAL PRIMARY KEY,
    name             VARCHAR(100)             NOT NULL,
    phone            VARCHAR(20),
    address          VARCHAR(255),
    active           BOOLEAN                  NOT NULL DEFAULT TRUE,
    created_at       TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by       INT REFERENCES account (id),
    last_modified_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_modified_by INT REFERENCES account (id),
    deleted_at       TIMESTAMP WITH TIME ZONE,
    deleted_by       INT REFERENCES account (id)
);

CREATE TABLE agency_employee
(
    agency_id        INT                      NOT NULL,
    employee_id      INT                      NOT NULL,
    hire_date        DATE                     NOT NULL,
    created_at       TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by       INT REFERENCES account (id),
    last_modified_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_modified_by INT REFERENCES account (id),
    deleted_at       TIMESTAMP WITH TIME ZONE,
    deleted_by       INT REFERENCES account (id),
    CONSTRAINT pk_agency_employee PRIMARY KEY (agency_id, employee_id),
    CONSTRAINT fk_agency_employee_agency FOREIGN KEY (agency_id) REFERENCES agency (id),
    CONSTRAINT fk_agency_employee_employee FOREIGN KEY (employee_id) REFERENCES employee (id)
);
--rollback DROP TABLE IF EXISTS agency_employee; DROP TABLE IF EXISTS agency; DROP TABLE IF EXISTS employee; DROP TABLE IF EXISTS customer;