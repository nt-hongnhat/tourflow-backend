--liquibase formatted sql

--changeset nthn:009-create-content labels:schema,content context:dev,staging,prod failOnError:true
--comment: Tạo bảng news, news_image, comment và feedback
CREATE TABLE news
(
    id               SERIAL PRIMARY KEY,
    tour_group_id    INT REFERENCES tour_group (id),
    title            VARCHAR(255)             NOT NULL,
    description      TEXT,
    created_date     TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    views            INT                      NOT NULL DEFAULT 0,
    likes            INT                      NOT NULL DEFAULT 0,
    active           BOOLEAN                  NOT NULL DEFAULT TRUE,
    created_at       TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by       INT REFERENCES account (id),
    last_modified_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_modified_by INT REFERENCES account (id),
    deleted_at       TIMESTAMP WITH TIME ZONE,
    deleted_by       INT REFERENCES account (id)
);

CREATE TABLE news_image
(
    id               SERIAL PRIMARY KEY,
    news_id          INT                      NOT NULL REFERENCES news (id),
    image_url        VARCHAR(500)             NOT NULL,
    sort_order       INT,
    created_at       TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by       INT REFERENCES account (id),
    last_modified_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_modified_by INT REFERENCES account (id),
    deleted_at       TIMESTAMP WITH TIME ZONE,
    deleted_by       INT REFERENCES account (id)
);

CREATE TABLE comment
(
    id               SERIAL PRIMARY KEY,
    news_id          INT                      NOT NULL REFERENCES news (id),
    account_id       INT                      NOT NULL REFERENCES account (id),
    content          TEXT                     NOT NULL,
    rating           NUMERIC(2, 1),
    created_date     TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_at       TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by       INT REFERENCES account (id),
    last_modified_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_modified_by INT REFERENCES account (id),
    deleted_at       TIMESTAMP WITH TIME ZONE,
    deleted_by       INT REFERENCES account (id),
    CONSTRAINT chk_comment_rating_range CHECK (rating IS NULL OR (rating >= 0 AND rating <= 5))
);

CREATE TABLE feedback
(
    id               SERIAL PRIMARY KEY,
    tour_id          INT                      NOT NULL REFERENCES tour (id),
    account_id       INT                      NOT NULL REFERENCES account (id),
    content          TEXT                     NOT NULL,
    rating           NUMERIC(2, 1)            NOT NULL,
    created_date     TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_at       TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by       INT REFERENCES account (id),
    last_modified_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_modified_by INT REFERENCES account (id),
    deleted_at       TIMESTAMP WITH TIME ZONE,
    deleted_by       INT REFERENCES account (id),
    CONSTRAINT chk_feedback_rating_range CHECK (rating >= 0 AND rating <= 5)
);
--rollback DROP TABLE IF EXISTS feedback; DROP TABLE IF EXISTS comment; DROP TABLE IF EXISTS news_image; DROP TABLE IF EXISTS news;