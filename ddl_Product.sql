CREATE TABLE product
(
    prod_id   INT          NOT NULL,
    prod_name VARCHAR(255) NULL,
    price     INT          NOT NULL,
    CONSTRAINT pk_product PRIMARY KEY (prod_id)
);