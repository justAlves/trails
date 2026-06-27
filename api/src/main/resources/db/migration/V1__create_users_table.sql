CREATE TABLE "users" (
    id varchar(26) NOT NULL,
    name varchar(255) NOT NULL,
    email varchar(255) NOT NULL UNIQUE,
    password varchar(255) NOT NULL,
    created_at timestamp,
    PRIMARY KEY (id)
);