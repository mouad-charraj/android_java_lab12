<?php
// Réalisé par CHARRAJ Mouad aka ZERO-XR7

class Connexion {
    private $connexion_mouad;

    public function __construct() {
        $host_mouad = 'localhost';
        $dbname_mouad = 'localisation';
        $login_mouad = 'root';
        $password_mouad = '';

        try {
            // Se connecter d'abord au serveur MySQL sans specifier la base
            $dsn_mouad = "mysql:host=$host_mouad;charset=utf8";
            $this->connexion_mouad = new PDO($dsn_mouad, $login_mouad, $password_mouad, [
                PDO::ATTR_ERRMODE => PDO::ERRMODE_EXCEPTION,
                PDO::ATTR_DEFAULT_FETCH_MODE => PDO::FETCH_ASSOC
            ]);

            // Creer la base de donnees si elle n'existe pas
            $this->connexion_mouad->exec("CREATE DATABASE IF NOT EXISTS `$dbname_mouad` DEFAULT CHARACTER SET utf8 COLLATE utf8_general_ci");

            // Selectionner la base de donnees
            $this->connexion_mouad->exec("USE `$dbname_mouad`");

            // Creer la table position si elle n'existe pas
            $sqlTable_mouad = "CREATE TABLE IF NOT EXISTS `position` (
                `id` int(11) NOT NULL PRIMARY KEY AUTO_INCREMENT,
                `latitude` double NOT NULL,
                `longitude` double NOT NULL,
                `date_position` datetime NOT NULL,
                `imei` varchar(50) NOT NULL
            ) ENGINE=InnoDB DEFAULT CHARSET=latin1";
            $this->connexion_mouad->exec($sqlTable_mouad);

        } catch (Exception $e_mouad) {
            die('Erreur : ' . $e_mouad->getMessage());
        }
    }

    function getConnexion_mouad() {
        return $this->connexion_mouad;
    }
}
