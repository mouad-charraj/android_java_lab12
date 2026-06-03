<?php
// Réalisé par CHARRAJ Mouad aka ZERO-XR7

header('Content-Type: application/json; charset=utf-8');

if($_SERVER["REQUEST_METHOD"] != "POST"){
    http_response_code(405);
    echo json_encode(["ok" => false, "error" => "POST required"]);
    exit;
}

include_once __DIR__ . '/service/PositionService.php';
include_once __DIR__ . '/classe/Position.php';

// Lecture POST
$latitude_mouad = $_POST['latitude'] ?? null;
$longitude_mouad = $_POST['longitude'] ?? null;
$date_mouad = $_POST['date'] ?? null;
$imei_mouad = $_POST['imei'] ?? null;

// IP vue côté serveur (objectif TP)
$ip_mouad = $_SERVER['REMOTE_ADDR'];

if ($latitude_mouad === null || $longitude_mouad === null || $date_mouad === null || $imei_mouad === null) {
    http_response_code(400);
    echo json_encode(["ok" => false, "error" => "Missing params", "ip" => $ip_mouad]);
    exit;
}

try {
    $ss_mouad = new PositionService();
    $ss_mouad->create(new Position(null, $latitude_mouad, $longitude_mouad, $date_mouad, $imei_mouad));
    echo json_encode(["ok" => true, "ip" => $ip_mouad]);
} catch(Exception $e_mouad) {
    http_response_code(500);
    echo json_encode(["ok" => false, "error" => $e_mouad->getMessage(), "ip" => $ip_mouad]);
}
