CREATE TABLE message (
    id    BIGINT PRIMARY KEY,
    texte VARCHAR(255) NOT NULL
);

INSERT INTO message (id, texte) VALUES (1, 'Hello Java');
