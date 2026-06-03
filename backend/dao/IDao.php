<?php
// Réalisé par CHARRAJ Mouad aka ZERO-XR7

interface IDao {
    public function create($obj_mouad);
    public function update($obj_mouad);
    public function delete($obj_mouad);
    public function getById($obj_mouad);
    public function getAll();
}
