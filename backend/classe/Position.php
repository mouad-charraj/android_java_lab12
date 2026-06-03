<?php
// Réalisé par CHARRAJ Mouad aka ZERO-XR7

class Position {
    private $id_mouad;
    private $latitude_mouad;
    private $longitude_mouad;
    private $date_mouad;
    private $imei_mouad;

    function __construct($id_mouad, $latitude_mouad, $longitude_mouad, $date_mouad, $imei_mouad) {
        $this->id_mouad = $id_mouad;
        $this->latitude_mouad = $latitude_mouad;
        $this->longitude_mouad = $longitude_mouad;
        $this->date_mouad = $date_mouad;
        $this->imei_mouad = $imei_mouad;
    }

    function getId_mouad() { return $this->id_mouad; }
    function getLatitude_mouad() { return $this->latitude_mouad; }
    function getLongitude_mouad() { return $this->longitude_mouad; }
    function getDate_mouad() { return $this->date_mouad; }
    function getImei_mouad() { return $this->imei_mouad; }

    function setId_mouad($id_mouad) { $this->id_mouad = $id_mouad; }
    function setLatitude_mouad($latitude_mouad) { $this->latitude_mouad = $latitude_mouad; }
    function setLongitude_mouad($longitude_mouad) { $this->longitude_mouad = $longitude_mouad; }
    function setDate_mouad($date_mouad) { $this->date_mouad = $date_mouad; }
    function setImei_mouad($imei_mouad) { $this->imei_mouad = $imei_mouad; }
}
