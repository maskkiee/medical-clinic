CREATE TABLE IF NOT EXISTS patients (
    id              BIGSERIAL    PRIMARY KEY,
    email           VARCHAR      NOT NULL UNIQUE,
    password        VARCHAR      NOT NULL,
    id_card_no        VARCHAR      NOT NULL,
    first_name       VARCHAR      NOT NULL,
    last_name        VARCHAR      NOT NULL,
    phone_number     VARCHAR      NOT NULL,
    birth_date       DATE         NOT NULL
);