CREATE TABLE authors (
    id   SERIAL PRIMARY KEY,
    name        VARCHAR(255) NOT NULL,
    nationality VARCHAR(100) NOT NULL
);

CREATE TABLE books (
    id        SERIAL PRIMARY KEY,
    title     VARCHAR(255) NOT NULL,
    isbn      VARCHAR(20)  NOT NULL UNIQUE,
    author_id INTEGER      NOT NULL REFERENCES authors (id) ON DELETE CASCADE
);