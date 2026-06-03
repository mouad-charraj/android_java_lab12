<?php
// Réalisé par CHARRAJ Mouad aka ZERO-XR7

if ($_SERVER["REQUEST_METHOD"] == "POST") {
    include_once __DIR__ . '/service/PositionService.php';
    showPositions_mouad();
}

function showPositions_mouad() {
    $cs_mouad = new PositionService();
    header('Content-type: application/json; charset=utf-8');
    echo json_encode(array("positions" => $cs_mouad->getAll()));
}
