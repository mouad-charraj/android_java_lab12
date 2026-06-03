<?php
// Réalisé par CHARRAJ Mouad aka ZERO-XR7

include_once __DIR__ . '/../dao/IDao.php';
include_once __DIR__ . '/../classe/Position.php';
include_once __DIR__ . '/../connexion/Connexion.php';

class PositionService implements IDao {
    private $connexion_mouad;

    public function __construct() {
        $this->connexion_mouad = new Connexion();
    }

    public function create($position_mouad) {
        $sql_mouad = "INSERT INTO `position`(`latitude`, `longitude`, `date_position`, `imei`) VALUES (?, ?, ?, ?)";
        
        $stmt_mouad = $this->connexion_mouad->getConnexion_mouad()->prepare($sql_mouad);
        
        $stmt_mouad->execute([
            $position_mouad->getLatitude_mouad(),
            $position_mouad->getLongitude_mouad(),
            $position_mouad->getDate_mouad(),
            $position_mouad->getImei_mouad()
        ]);
        
        return true;
    }

    public function getAll() {
        $query_mouad = "SELECT `id`, `latitude`, `longitude`, `date_position`, `date_position` AS `date`, `imei` FROM `position`";
        $req_mouad = $this->connexion_mouad->getConnexion_mouad()->prepare($query_mouad);
        $req_mouad->execute();
        return $req_mouad->fetchAll(PDO::FETCH_ASSOC);
    }

    public function update($obj_mouad) {}
    public function delete($obj_mouad) {}
    public function getById($obj_mouad) {}
}
