DROP DATABASE IF EXISTS helpdesk;
CREATE DATABASE helpdesk CHARACTER SET utf8mb4;
USE helpdesk;
CREATE TABLE utilisateur
(
    id_utilisateur INT AUTO_INCREMENT PRIMARY KEY,
    nom            VARCHAR(50)                     NOT NULL,
    prenom         VARCHAR(50)                     NOT NULL,
    password_hash  VARCHAR(255)                    NOT NULL,
    email          VARCHAR(100)                    NOT NULL UNIQUE,
    role           ENUM ('DEMANDEUR','TECHNICIEN') NOT NULL,
    actif          BOOLEAN                         NOT NULL DEFAULT TRUE
);
CREATE TABLE categorie
(
    id_categorie INT AUTO_INCREMENT PRIMARY KEY,
    libelle      VARCHAR(40) NOT NULL UNIQUE
);
CREATE TABLE ticket
(
    id_ticket       INT AUTO_INCREMENT PRIMARY KEY,
    titre           VARCHAR(120)                                          NOT NULL,
    description     TEXT                                                  NOT NULL,
    priorite        ENUM ('BASSE','NORMALE','HAUTE')                      NOT NULL DEFAULT 'NORMALE',
    statut          ENUM ('NOUVEAU','EN_COURS','RESOLU','FERME','ANNULE') NOT NULL
                                                                                   DEFAULT 'NOUVEAU',
    id_demandeur    INT                                                   NOT NULL,
    id_technicien   INT                                                   NULL, -- rempli à la prise en charge
    id_categorie    INT                                                   NOT NULL,
    date_creation   DATETIME                                              NOT NULL DEFAULT CURRENT_TIMESTAMP,
    date_resolution DATETIME                                              NULL,
    solution        TEXT                                                  NULL,
    FOREIGN KEY (id_demandeur) REFERENCES utilisateur (id_utilisateur),
    FOREIGN KEY (id_technicien) REFERENCES utilisateur (id_utilisateur),
    FOREIGN KEY (id_categorie) REFERENCES categorie (id_categorie)
);
CREATE TABLE historique
(
    id_historique  INT AUTO_INCREMENT PRIMARY KEY,
    id_ticket      INT         NOT NULL,
    id_auteur      INT         NOT NULL,
    ancien_statut  VARCHAR(10) NULL, -- NULL à la création du ticket
    nouveau_statut VARCHAR(10) NOT NULL,
    date_action    DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_ticket) REFERENCES ticket (id_ticket),
    FOREIGN KEY (id_auteur) REFERENCES utilisateur (id_utilisateur)
);
CREATE TABLE commentaire
(
    id_commentaire   INT AUTO_INCREMENT PRIMARY KEY,
    id_ticket        INT          NOT NULL,
    id_auteur        INT          NOT NULL,
    text             VARCHAR(300) NOT NULL,
    date_commentaire DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_ticket) REFERENCES ticket (id_ticket),
    FOREIGN KEY (id_auteur) REFERENCES utilisateur (id_utilisateur)
);
-- Jeu de données de test
INSERT INTO categorie (libelle)
VALUES ('Matériel'),
       ('Logiciel'),
       ('Réseau'),
       ('Comptes et accès');
INSERT INTO utilisateur (nom, prenom, email, password_hash, role, actif)
VALUES ('Moreau', 'Lucas', 'lucas.moreau@technord.fr',
        '$6$3utKPyhk$3A7gBoQzSCwZ8VINQAuFGvKZsNh8ok40OEzwUVu/U2qZz1ntUNTrR1V.WU0Lb6EnWxwRoQUNadlw/igqnq.eV/',
        'TECHNICIEN', TRUE), -- id 1
       ('Benali', 'Sami', 'sami.benali@technord.fr',
        '$6$3utKPyhk$3A7gBoQzSCwZ8VINQAuFGvKZsNh8ok40OEzwUVu/U2qZz1ntUNTrR1V.WU0Lb6EnWxwRoQUNadlw/igqnq.eV/',
        'TECHNICIEN', TRUE), -- id 2
       ('Faure', 'Emma', 'emma.faure@technord.fr',
        '$6$3utKPyhk$3A7gBoQzSCwZ8VINQAuFGvKZsNh8ok40OEzwUVu/U2qZz1ntUNTrR1V.WU0Lb6EnWxwRoQUNadlw/igqnq.eV/',
        'DEMANDEUR', TRUE),  -- id 3
       ('Garnier', 'Paul', 'paul.garnier@technord.fr',
        '$6$3utKPyhk$3A7gBoQzSCwZ8VINQAuFGvKZsNh8ok40OEzwUVu/U2qZz1ntUNTrR1V.WU0Lb6EnWxwRoQUNadlw/igqnq.eV/',
        'DEMANDEUR', TRUE),  -- id 4
       ('Lefèvre', 'Marc', 'marc.lefevre@technord.fr',
        '$6$3utKPyhk$3A7gBoQzSCwZ8VINQAuFGvKZsNh8ok40OEzwUVu/U2qZz1ntUNTrR1V.WU0Lb6EnWxwRoQUNadlw/igqnq.eV/',
        'DEMANDEUR', FALSE); -- id 5,
INSERT INTO ticket (titre, description, priorite, statut, id_demandeur,
                    id_technicien, id_categorie, date_resolution, solution)
VALUES ('Imprimante bloquée', 'L''imprimante du 2e étage affiche une erreur 50.4',
        'NORMALE', 'NOUVEAU', 3, NULL, 1, NULL, NULL),
       ('Plus d''accès au VPN', 'Connexion VPN refusée depuis ce matin', 'HAUTE',
        'EN_COURS', 4, 1, 3, NULL, NULL),
       ('Excel plante à l''ouverture', 'Plantage sur le fichier budget.xlsx', 'BASSE',
        'RESOLU', 3, 2, 2, NOW(),
        'Réparation de l''installation Office et suppression du cache');
INSERT INTO historique (id_ticket, id_auteur, ancien_statut, nouveau_statut)
VALUES (1, 3, NULL, 'NOUVEAU'),
       (2, 4, NULL, 'NOUVEAU'),
       (2, 1, 'NOUVEAU', 'EN_COURS'),
       (3, 3, NULL, 'NOUVEAU'),
       (3, 2, 'NOUVEAU', 'EN_COURS'),
       (3, 2, 'EN_COURS',
        'RESOLU');
INSERT INTO commentaire (id_ticket, id_auteur, text, date_commentaire)
VALUES (2, 4, 'la connexion est serrement bloqué par le pare-feu', NOW());