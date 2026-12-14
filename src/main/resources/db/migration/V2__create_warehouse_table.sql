create table if not exists warehouse
(
    id              UUID PRIMARY KEY,
    name            VARCHAR(255) NOT NULL,
    address         VARCHAR(255),
    description     VARCHAR(255)
);