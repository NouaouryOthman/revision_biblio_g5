CREATE DATABASE IF NOT EXISTS revision_biblio CHARACTER SET utf8mb4;
USE revision_biblio;
SET NAMES utf8mb4;

DROP TABLE IF EXISTS livres;
CREATE TABLE livres (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    titre       VARCHAR(150) NOT NULL,
    auteur      VARCHAR(100) NOT NULL,
    annee       INT NOT NULL,
    disponible  BOOLEAN NOT NULL DEFAULT TRUE
);

INSERT INTO livres (titre, auteur, annee, disponible) VALUES
    ('L''Étranger', 'Albert Camus', 1942, TRUE),
    ('La Peste', 'Albert Camus', 1947, FALSE),
    ('Le Fils du pauvre', 'Mouloud Feraoun', 1950, TRUE),
    ('La Boîte à merveilles', 'Ahmed Sefrioui', 1954, TRUE),
    ('Clean Code', 'Robert C. Martin', 2008, FALSE);
