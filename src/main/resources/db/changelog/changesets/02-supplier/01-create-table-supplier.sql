-- liquibase formatted sql
-- changeset deepak.khanal:-supplier-create-v1
-- preconditions onFail:CONTINUE onError:HALT
CREATE TABLE IF NOT EXISTS `supplier`
(
    id       INT                AUTO_INCREMENT NOT NULL,
    full_name VARCHAR(255)        NOT NULL,
    email     VARCHAR(255)        NOT NULL,
    password  VARCHAR(255)        NOT NULL,
    address   VARCHAR(255)        NOT NULL,
    created_at TIMESTAMP          NOT NULL,
    updated_at TIMESTAMP          NOT NULL,
    profile_picture VARCHAR(255)   NOT NULL,
    CONSTRAINT pk_supplier        PRIMARY KEY(id)

);
-- liquibase formatted sql
-- changeset deepak.khanal:supplier-add-is-deleted-v1

ALTER TABLE `supplier`

    ADD COLUMN is_deleted BOOLEAN NOT NULL DEFAULT FALSE;

-- liquibase formatted sql
-- changeset deepak.khanal:-supplier-alter-v1

ALTER TABLE `supplier`
    ADD COLUMN profile_picture VARCHAR(255)   NOT NULL;