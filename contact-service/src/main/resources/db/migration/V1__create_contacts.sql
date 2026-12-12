-- increment must match allocationSize in the Contact entity
CREATE SEQUENCE contact_seq START WITH 1 INCREMENT BY 50;

CREATE TABLE contacts (
    id           BIGINT       PRIMARY KEY,
    first_name   VARCHAR(100) NOT NULL,
    last_name    VARCHAR(100) NOT NULL,
    email        VARCHAR(255) NOT NULL,
    phone_number VARCHAR(20)  NOT NULL,
    CONSTRAINT uk_contacts_email UNIQUE (email)
);
