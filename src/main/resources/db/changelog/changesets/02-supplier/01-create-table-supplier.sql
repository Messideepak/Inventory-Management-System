-- liquibase formatted sql
-- changeset deepak.khanal:-supplier-create-v1
-- preconditions onFail:CONTINUE onError:HALT
CREATE TABLE IF NOT EXISTS `supplier`
(
    id       INT                AUTO_INCREMENT NOT NULL PRIMARY KEY,
    full_name VARCHAR(255)        NOT NULL,
    email     VARCHAR(255)        NOT NULL,
    password  VARCHAR(255)        NOT NULL,
    address   VARCHAR(255)        NOT NULL,
    created_at TIMESTAMP          NOT NULL,
    updated_at TIMESTAMP          NOT NULL,
    profile_picture VARCHAR(255)   NOT NULL,
    role VARCHAR(255)      NOT NULL ,
    is_deleted BOOLEAN NOT NULL DEFAULT FALSE

);


