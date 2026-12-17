--liquibase formatted sql

--changeset nthn:008-create-inventory-and-booking labels:schema,inventory,booking context:dev,staging,prod failOnError:true
--comment: Tạo bảng đợt khởi hành, vé, phụ thu, ticket_surcharge (khóa kép), booking và booking_detail
CREATE TABLE tour_departure
(
    id               SERIAL PRIMARY KEY,
    tour_id          INT                      NOT NULL REFERENCES tour (id),
    departure_date   DATE                     NOT NULL,
    return_date      DATE                     NOT NULL,
    max_slot         INT                      NOT NULL,
    available_slot   INT                      NOT NULL,
    status           VARCHAR(30)              NOT NULL,
    created_at       TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by       INT REFERENCES account (id),
    last_modified_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_modified_by INT REFERENCES account (id),
    deleted_at       TIMESTAMP WITH TIME ZONE,
    deleted_by       INT REFERENCES account (id),
    CONSTRAINT chk_departure_dates CHECK (return_date >= departure_date),
    CONSTRAINT chk_departure_slots CHECK (max_slot >= 0 AND
                                          available_slot >= 0 AND
                                          available_slot <= max_slot)
);

CREATE TABLE tour_ticket
(
    id               SERIAL PRIMARY KEY,
    departure_id     INT                      NOT NULL REFERENCES tour_departure (id),
    agency_id        INT                      NOT NULL REFERENCES agency (id),
    name             VARCHAR(255)             NOT NULL,
    price_group      VARCHAR(100),
    unit_price       NUMERIC(18, 2)           NOT NULL,
    quantity         INT                      NOT NULL,
    created_at       TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by       INT REFERENCES account (id),
    last_modified_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_modified_by INT REFERENCES account (id),
    deleted_at       TIMESTAMP WITH TIME ZONE,
    deleted_by       INT REFERENCES account (id),
    CONSTRAINT chk_ticket_price_non_negative CHECK (unit_price >= 0),
    CONSTRAINT chk_ticket_quantity_non_negative CHECK (quantity >= 0)
);

CREATE TABLE surcharge
(
    id               SERIAL PRIMARY KEY,
    name             VARCHAR(100)             NOT NULL,
    value            NUMERIC(18, 2)           NOT NULL,
    created_at       TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by       INT REFERENCES account (id),
    last_modified_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_modified_by INT REFERENCES account (id),
    deleted_at       TIMESTAMP WITH TIME ZONE,
    deleted_by       INT REFERENCES account (id),
    CONSTRAINT chk_surcharge_value_non_negative CHECK (value >= 0)
);

CREATE TABLE ticket_surcharge
(
    tour_ticket_id   INT                      NOT NULL,
    surcharge_id     INT                      NOT NULL,
    created_at       TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by       INT REFERENCES account (id),
    last_modified_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_modified_by INT REFERENCES account (id),
    deleted_at       TIMESTAMP WITH TIME ZONE,
    deleted_by       INT REFERENCES account (id),
    CONSTRAINT pk_ticket_surcharge PRIMARY KEY (tour_ticket_id, surcharge_id),
    CONSTRAINT fk_ticket_surcharge_ticket FOREIGN KEY (tour_ticket_id) REFERENCES tour_ticket (id),
    CONSTRAINT fk_ticket_surcharge_surcharge FOREIGN KEY (surcharge_id) REFERENCES surcharge (id)
);

CREATE TABLE booking
(
    id               SERIAL PRIMARY KEY,
    customer_id      INT                      NOT NULL REFERENCES customer (id),
    booking_date     TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    payment_status   VARCHAR(30)              NOT NULL,
    note             VARCHAR(500),
    created_at       TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by       INT REFERENCES account (id),
    last_modified_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_modified_by INT REFERENCES account (id),
    deleted_at       TIMESTAMP WITH TIME ZONE,
    deleted_by       INT REFERENCES account (id)
);

CREATE TABLE booking_detail
(
    id               SERIAL PRIMARY KEY,
    booking_id       INT                      NOT NULL REFERENCES booking (id),
    tour_ticket_id   INT                      NOT NULL REFERENCES tour_ticket (id),
    quantity         INT                      NOT NULL,
    unit_price       NUMERIC(18, 2)           NOT NULL,
    surcharge_amount NUMERIC(18, 2)           NOT NULL DEFAULT 0,
    created_at       TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by       INT REFERENCES account (id),
    last_modified_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_modified_by INT REFERENCES account (id),
    deleted_at       TIMESTAMP WITH TIME ZONE,
    deleted_by       INT REFERENCES account (id),
    CONSTRAINT chk_booking_detail_qty_positive CHECK (quantity > 0),
    CONSTRAINT chk_booking_detail_price_non_negative CHECK (unit_price >= 0 AND surcharge_amount >= 0)
);
--rollback DROP TABLE IF EXISTS booking_detail; DROP TABLE IF EXISTS booking; DROP TABLE IF EXISTS ticket_surcharge; DROP TABLE IF EXISTS surcharge; DROP TABLE IF EXISTS tour_ticket; DROP TABLE IF EXISTS tour_departure;