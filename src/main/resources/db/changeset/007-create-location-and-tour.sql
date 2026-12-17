--liquibase formatted sql

--changeset nthn:007-create-location-and-tour labels:schema,location,tour context:dev,staging,prod failOnError:true
--comment: Tạo các bảng địa lý, danh mục, tour, lịch trình, ảnh tour và bảng nối tour_destination (khóa kép)
CREATE TABLE province
(
    id               SERIAL PRIMARY KEY,
    name             VARCHAR(100)             NOT NULL,
    created_at       TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by       INT REFERENCES account (id),
    last_modified_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_modified_by INT REFERENCES account (id),
    deleted_at       TIMESTAMP WITH TIME ZONE,
    deleted_by       INT REFERENCES account (id)
);

CREATE TABLE district
(
    id               SERIAL PRIMARY KEY,
    province_id      INT                      NOT NULL REFERENCES province (id),
    name             VARCHAR(100)             NOT NULL,
    created_at       TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by       INT REFERENCES account (id),
    last_modified_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_modified_by INT REFERENCES account (id),
    deleted_at       TIMESTAMP WITH TIME ZONE,
    deleted_by       INT REFERENCES account (id)
);

CREATE TABLE place
(
    id               SERIAL PRIMARY KEY,
    district_id      INT                      NOT NULL REFERENCES district (id),
    name             VARCHAR(255)             NOT NULL,
    address          VARCHAR(255),
    description      TEXT,
    created_at       TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by       INT REFERENCES account (id),
    last_modified_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_modified_by INT REFERENCES account (id),
    deleted_at       TIMESTAMP WITH TIME ZONE,
    deleted_by       INT REFERENCES account (id)
);

CREATE TABLE place_image
(
    id               SERIAL PRIMARY KEY,
    place_id         INT                      NOT NULL REFERENCES place (id),
    image_url        VARCHAR(500)             NOT NULL,
    sort_order       INT,
    created_at       TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by       INT REFERENCES account (id),
    last_modified_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_modified_by INT REFERENCES account (id),
    deleted_at       TIMESTAMP WITH TIME ZONE,
    deleted_by       INT REFERENCES account (id)
);

CREATE TABLE category
(
    id               SERIAL PRIMARY KEY,
    name             VARCHAR(100)             NOT NULL,
    slug             VARCHAR(120)             NOT NULL,
    description      TEXT,
    created_at       TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by       INT REFERENCES account (id),
    last_modified_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_modified_by INT REFERENCES account (id),
    deleted_at       TIMESTAMP WITH TIME ZONE,
    deleted_by       INT REFERENCES account (id)
);

CREATE UNIQUE INDEX uk_category_slug_active
    ON category (slug) WHERE deleted_at IS NULL;

CREATE TABLE tour_group
(
    id               SERIAL PRIMARY KEY,
    category_id      INT                      NOT NULL REFERENCES category (id),
    name             VARCHAR(100)             NOT NULL,
    slug             VARCHAR(120)             NOT NULL,
    description      TEXT,
    created_at       TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by       INT REFERENCES account (id),
    last_modified_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_modified_by INT REFERENCES account (id),
    deleted_at       TIMESTAMP WITH TIME ZONE,
    deleted_by       INT REFERENCES account (id)
);

CREATE UNIQUE INDEX uk_tour_group_slug_active
    ON tour_group (slug) WHERE deleted_at IS NULL;

CREATE TABLE tour
(
    id                   SERIAL PRIMARY KEY,
    tour_group_id        INT                      NOT NULL REFERENCES tour_group (id),
    departure_place_id   INT REFERENCES place (id),
    destination_place_id INT REFERENCES place (id),
    name                 VARCHAR(255)             NOT NULL,
    days                 INT                      NOT NULL,
    nights               INT                      NOT NULL,
    transport            VARCHAR(100),
    description          TEXT,
    active               BOOLEAN                  NOT NULL DEFAULT TRUE,
    created_at           TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by           INT REFERENCES account (id),
    last_modified_at     TIMESTAMP WITH TIME ZONE,
    last_modified_by     INT REFERENCES account (id),
    deleted_at           TIMESTAMP WITH TIME ZONE,
    deleted_by           INT REFERENCES account (id),
    CONSTRAINT chk_tour_days_non_negative CHECK (days >= 0),
    CONSTRAINT chk_tour_nights_non_negative CHECK (nights >= 0)
);

CREATE TABLE tour_destination
(
    tour_id          INT                      NOT NULL,
    place_id         INT                      NOT NULL,
    visit_order      INT,
    created_at       TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by       INT REFERENCES account (id),
    last_modified_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_modified_by INT REFERENCES account (id),
    deleted_at       TIMESTAMP WITH TIME ZONE,
    deleted_by       INT REFERENCES account (id),
    CONSTRAINT pk_tour_destination PRIMARY KEY (tour_id, place_id),
    CONSTRAINT fk_tour_destination_tour FOREIGN KEY (tour_id) REFERENCES tour (id),
    CONSTRAINT fk_tour_destination_place FOREIGN KEY (place_id) REFERENCES place (id)
);

CREATE TABLE tour_schedule
(
    id               SERIAL PRIMARY KEY,
    tour_id          INT                      NOT NULL REFERENCES tour (id),
    day_number       INT                      NOT NULL,
    title            VARCHAR(255)             NOT NULL,
    description      TEXT,
    created_at       TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by       INT REFERENCES account (id),
    last_modified_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_modified_by INT REFERENCES account (id),
    deleted_at       TIMESTAMP WITH TIME ZONE,
    deleted_by       INT REFERENCES account (id),
    CONSTRAINT chk_tour_schedule_day_positive CHECK (day_number >= 1)
);

CREATE TABLE tour_image
(
    id               SERIAL PRIMARY KEY,
    tour_id          INT                      NOT NULL REFERENCES tour (id),
    image_url        VARCHAR(500)             NOT NULL,
    sort_order       INT,
    created_at       TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by       INT REFERENCES account (id),
    last_modified_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_modified_by INT REFERENCES account (id),
    deleted_at       TIMESTAMP WITH TIME ZONE,
    deleted_by       INT REFERENCES account (id)
);
--rollback DROP TABLE IF EXISTS tour_image; DROP TABLE IF EXISTS tour_schedule; DROP TABLE IF EXISTS tour_destination; DROP TABLE IF EXISTS tour; DROP TABLE IF EXISTS tour_group; DROP TABLE IF EXISTS category; DROP TABLE IF EXISTS place_image; DROP TABLE IF EXISTS place; DROP TABLE IF EXISTS district; DROP TABLE IF EXISTS province;