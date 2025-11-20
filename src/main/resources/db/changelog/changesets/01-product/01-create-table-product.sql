-- liquibase formatted sql
-- changeset deepak.khanal:-product-create-v1
-- preconditions onFail:CONTINUE onError:HALT
CREATE TABLE IF NOT EXISTS `product`
(
    id    INT         AUTO_INCREMENT NOT NULL,
    full_name         VARCHAR(255)          NOT NULL,
    category          VARCHAR(255)           NOT NULL,
    price             DOUBLE         NOT NULL,
    quantity          INT          NOT NULL,
    supplier_id        INT              NOT NULL,
    created_at        TIMESTAMP        NOT NULL,
    updated_at       TIMESTAMP        NOT NULL,
    is_deleted        BOOLEAN         DEFAULT false,
    CONSTRAINT  pk_product          PRIMARY KEY(id)
);