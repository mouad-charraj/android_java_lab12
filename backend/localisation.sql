-- Base de données: localisation
-- Réalisé par CHARRAJ Mouad aka ZERO-XR7

CREATE DATABASE IF NOT EXISTS `localisation` DEFAULT CHARACTER SET utf8 COLLATE utf8_general_ci;
USE `localisation`;

CREATE TABLE IF NOT EXISTS `position` (
  `id` int(11) NOT NULL PRIMARY KEY AUTO_INCREMENT,
  `latitude` double NOT NULL,
  `longitude` double NOT NULL,
  `date` datetime NOT NULL,
  `imei` varchar(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
