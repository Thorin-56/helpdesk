-- phpMyAdmin SQL Dump
-- version 5.2.2deb1+deb13u1
-- https://www.phpmyadmin.net/
--
-- Hôte : localhost:3306
-- Généré le : dim. 13 déc. 2026 à 21:33
-- Version du serveur : 11.8.9-MariaDB-0+deb13u1 from Debian
-- Version de PHP : 8.4.28

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de données : `helpdesk`
--

-- --------------------------------------------------------

--
-- Structure de la table `categorie`
--

CREATE TABLE `categorie` (
  `id_categorie` int(11) NOT NULL,
  `libelle` varchar(40) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_uca1400_ai_ci;

--
-- Déchargement des données de la table `categorie`
--

INSERT INTO `categorie` (`id_categorie`, `libelle`) VALUES
(4, 'Comptes et accès'),
(2, 'Logiciel'),
(1, 'Matériel'),
(3, 'Réseau');

-- --------------------------------------------------------

--
-- Structure de la table `commentaire`
--

CREATE TABLE `commentaire` (
  `id_commentaire` int(11) NOT NULL,
  `id_ticket` int(11) NOT NULL,
  `id_auteur` int(11) NOT NULL,
  `text` varchar(300) NOT NULL,
  `date_commentaire` datetime NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_uca1400_ai_ci;

--
-- Déchargement des données de la table `commentaire`
--

INSERT INTO `commentaire` (`id_commentaire`, `id_ticket`, `id_auteur`, `text`, `date_commentaire`) VALUES
(5, 2, 4, 'la connexion est serrement bloqué par le pare-feu', '2026-12-11 17:15:54');

-- --------------------------------------------------------

--
-- Structure de la table `historique`
--

CREATE TABLE `historique` (
  `id_historique` int(11) NOT NULL,
  `id_ticket` int(11) NOT NULL,
  `id_auteur` int(11) NOT NULL,
  `ancien_statut` varchar(10) DEFAULT NULL,
  `nouveau_statut` varchar(10) NOT NULL,
  `date_action` datetime NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_uca1400_ai_ci;

--
-- Déchargement des données de la table `historique`
--

INSERT INTO `historique` (`id_historique`, `id_ticket`, `id_auteur`, `ancien_statut`, `nouveau_statut`, `date_action`) VALUES
(1, 1, 3, NULL, 'NOUVEAU', '2026-12-11 17:15:54'),
(2, 2, 4, NULL, 'NOUVEAU', '2026-12-11 17:15:54'),
(3, 2, 1, 'NOUVEAU', 'EN_COURS', '2026-12-11 17:15:54'),
(4, 3, 3, NULL, 'NOUVEAU', '2026-12-11 17:15:54'),
(5, 3, 2, 'NOUVEAU', 'EN_COURS', '2026-12-11 17:15:54'),
(6, 3, 2, 'EN_COURS', 'RESOLU', '2026-12-11 17:15:54');

-- --------------------------------------------------------

--
-- Structure de la table `ticket`
--

CREATE TABLE `ticket` (
  `id_ticket` int(11) NOT NULL,
  `titre` varchar(120) NOT NULL,
  `description` text NOT NULL,
  `priorite` enum('BASSE','NORMALE','HAUTE') NOT NULL DEFAULT 'NORMALE',
  `statut` enum('NOUVEAU','EN_COURS','RESOLU','FERME','ANNULE') NOT NULL DEFAULT 'NOUVEAU',
  `id_demandeur` int(11) NOT NULL,
  `id_technicien` int(11) DEFAULT NULL,
  `id_categorie` int(11) NOT NULL,
  `date_creation` datetime NOT NULL DEFAULT current_timestamp(),
  `date_resolution` datetime DEFAULT NULL,
  `solution` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_uca1400_ai_ci;

--
-- Déchargement des données de la table `ticket`
--

INSERT INTO `ticket` (`id_ticket`, `titre`, `description`, `priorite`, `statut`, `id_demandeur`, `id_technicien`, `id_categorie`, `date_creation`, `date_resolution`, `solution`) VALUES
(1, 'Imprimante bloquée', 'L\'imprimante du 2e étage affiche une erreur 50.4', 'NORMALE', 'ANNULE', 3, NULL, 1, '2026-12-11 17:15:54', NULL, NULL),
(2, 'Plus d\'accès au VPN', 'Connexion VPN refusée depuis ce matin', 'HAUTE', 'FERME', 4, 1, 3, '2026-12-11 17:15:54', '2026-12-12 17:37:40', 'Ajout d\'un régle sur le pare-feu pour autorisé la connexion au serveur VPN'),
(3, 'Excel plante à l\'ouverture', 'Plantage sur le fichier budget.xlsx', 'BASSE', 'FERME', 3, 2, 2, '2026-12-11 17:15:54', '2026-12-11 17:15:54', 'Réparation de l\'installation Office et suppression du cache');

-- --------------------------------------------------------

--
-- Structure de la table `utilisateur`
--

CREATE TABLE `utilisateur` (
  `id_utilisateur` int(11) NOT NULL,
  `nom` varchar(50) NOT NULL,
  `prenom` varchar(50) NOT NULL,
  `email` varchar(100) NOT NULL,
  `password_hash` varchar(255) NOT NULL,
  `role` enum('DEMANDEUR','TECHNICIEN') NOT NULL,
  `actif` tinyint(1) NOT NULL DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_uca1400_ai_ci;

--
-- Déchargement des données de la table `utilisateur`
--

INSERT INTO `utilisateur` (`id_utilisateur`, `nom`, `prenom`, `email`, `password_hash`, `role`, `actif`) VALUES
(1, 'Moreau', 'Lucas', 'lucas.moreau@technord.fr', '$6$3utKPyhk$3A7gBoQzSCwZ8VINQAuFGvKZsNh8ok40OEzwUVu/U2qZz1ntUNTrR1V.WU0Lb6EnWxwRoQUNadlw/igqnq.eV/', 'TECHNICIEN', 1),
(2, 'Benali', 'Sami', 'sami.benali@technord.fr', '$6$3utKPyhk$3A7gBoQzSCwZ8VINQAuFGvKZsNh8ok40OEzwUVu/U2qZz1ntUNTrR1V.WU0Lb6EnWxwRoQUNadlw/igqnq.eV/', 'TECHNICIEN', 1),
(3, 'Faure', 'Emma', 'emma.faure@technord.fr', '$6$3utKPyhk$3A7gBoQzSCwZ8VINQAuFGvKZsNh8ok40OEzwUVu/U2qZz1ntUNTrR1V.WU0Lb6EnWxwRoQUNadlw/igqnq.eV/', 'DEMANDEUR', 1),
(4, 'Garnier', 'Paul', 'paul.garnier@technord.fr', '$6$3utKPyhk$3A7gBoQzSCwZ8VINQAuFGvKZsNh8ok40OEzwUVu/U2qZz1ntUNTrR1V.WU0Lb6EnWxwRoQUNadlw/igqnq.eV/', 'DEMANDEUR', 1),
(5, 'Lefèvre', 'Marc', 'marc.lefevre@technord.fr', '$6$3utKPyhk$3A7gBoQzSCwZ8VINQAuFGvKZsNh8ok40OEzwUVu/U2qZz1ntUNTrR1V.WU0Lb6EnWxwRoQUNadlw/igqnq.eV/', 'DEMANDEUR', 0);

--
-- Index pour les tables déchargées
--

--
-- Index pour la table `categorie`
--
ALTER TABLE `categorie`
  ADD PRIMARY KEY (`id_categorie`),
  ADD UNIQUE KEY `libelle` (`libelle`);

--
-- Index pour la table `commentaire`
--
ALTER TABLE `commentaire`
  ADD PRIMARY KEY (`id_commentaire`),
  ADD KEY `id_ticket` (`id_ticket`),
  ADD KEY `id_auteur` (`id_auteur`);

--
-- Index pour la table `historique`
--
ALTER TABLE `historique`
  ADD PRIMARY KEY (`id_historique`),
  ADD KEY `id_ticket` (`id_ticket`),
  ADD KEY `id_auteur` (`id_auteur`);

--
-- Index pour la table `ticket`
--
ALTER TABLE `ticket`
  ADD PRIMARY KEY (`id_ticket`),
  ADD KEY `id_demandeur` (`id_demandeur`),
  ADD KEY `id_technicien` (`id_technicien`),
  ADD KEY `id_categorie` (`id_categorie`);

--
-- Index pour la table `utilisateur`
--
ALTER TABLE `utilisateur`
  ADD PRIMARY KEY (`id_utilisateur`),
  ADD UNIQUE KEY `email` (`email`);

--
-- AUTO_INCREMENT pour les tables déchargées
--

--
-- AUTO_INCREMENT pour la table `categorie`
--
ALTER TABLE `categorie`
  MODIFY `id_categorie` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT pour la table `commentaire`
--
ALTER TABLE `commentaire`
  MODIFY `id_commentaire` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT pour la table `historique`
--
ALTER TABLE `historique`
  MODIFY `id_historique` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=57;

--
-- AUTO_INCREMENT pour la table `ticket`
--
ALTER TABLE `ticket`
  MODIFY `id_ticket` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=17;

--
-- AUTO_INCREMENT pour la table `utilisateur`
--
ALTER TABLE `utilisateur`
  MODIFY `id_utilisateur` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

-- --------------------------------------------------------

--
-- Structure de la vue `Test2`
--
DROP TABLE IF EXISTS `Test2`;

CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `Test2`  AS SELECT `utilisateur`.`id_utilisateur` AS `id_utilisateur`, `utilisateur`.`nom` AS `nom`, `utilisateur`.`prenom` AS `prenom`, `utilisateur`.`email` AS `email`, `utilisateur`.`role` AS `role`, `utilisateur`.`actif` AS `actif` FROM `utilisateur` WHERE `utilisateur`.`actif` = 1 ;

--
-- Contraintes pour les tables déchargées
--

--
-- Contraintes pour la table `commentaire`
--
ALTER TABLE `commentaire`
  ADD CONSTRAINT `commentaire_ibfk_1` FOREIGN KEY (`id_ticket`) REFERENCES `ticket` (`id_ticket`),
  ADD CONSTRAINT `commentaire_ibfk_2` FOREIGN KEY (`id_auteur`) REFERENCES `utilisateur` (`id_utilisateur`);

--
-- Contraintes pour la table `historique`
--
ALTER TABLE `historique`
  ADD CONSTRAINT `historique_ibfk_1` FOREIGN KEY (`id_ticket`) REFERENCES `ticket` (`id_ticket`),
  ADD CONSTRAINT `historique_ibfk_2` FOREIGN KEY (`id_auteur`) REFERENCES `utilisateur` (`id_utilisateur`);

--
-- Contraintes pour la table `ticket`
--
ALTER TABLE `ticket`
  ADD CONSTRAINT `ticket_ibfk_1` FOREIGN KEY (`id_demandeur`) REFERENCES `utilisateur` (`id_utilisateur`),
  ADD CONSTRAINT `ticket_ibfk_2` FOREIGN KEY (`id_technicien`) REFERENCES `utilisateur` (`id_utilisateur`),
  ADD CONSTRAINT `ticket_ibfk_3` FOREIGN KEY (`id_categorie`) REFERENCES `categorie` (`id_categorie`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
