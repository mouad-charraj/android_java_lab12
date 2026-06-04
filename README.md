# Lab 12 - Localisation GPS avec Volley et OpenStreetMap (osmdroid)

Realise par CHARRAJ Mouad aka ZERO-XR7

Ce projet est constitue d une application Android (frontend) et d une API PHP (backend) connectee a une base de donnees MySQL pour stocker et afficher les positions geographiques (GPS) de l appareil en temps reel.

Note importante : Google Maps exigeant l activation d un compte de facturation payant (carte bancaire) pour generer une cle API active, ce projet utilise OpenStreetMap (via la bibliotheque osmdroid) comme alternative 100% libre et gratuite. Le concept reste rigoureusement le meme : recuperation des coordonnees stockees en base de donnees via des requetes HTTP Volley et positionnement dynamique des marqueurs sur la carte.

## Structure du projet

- backend/ : Contient les scripts PHP et le script SQL pour initialiser la base de donnees.
  - classe/Position.php : Modele representant une position.
  - connexion/Connexion.php : Singleton de connexion PDO (avec auto-creation automatique de la base et de la table).
  - dao/IDao.php : Interface standard pour le CRUD.
  - service/PositionService.php : Implementation de la DAO pour INSERT et SELECT.
  - createPosition.php : API d insertion de position en base de donnees.
  - showPositions.php : API listant les positions enregistrees sous format JSON.
  - localisation.sql : Script SQL pour la base de donnees (optionnel car la base s auto-initialise).
- frontend/ : Projet Android Studio complet.
  - MainActivity : Service d ecoute GPS et envoi vers le backend via Volley (avec variables personnalisees).
  - MapsActivity : Affichage des marqueurs de position sur une carte OpenStreetMap (sans cle API necessaire).



---

## Video Demonstration


https://github.com/user-attachments/assets/8f143d9f-e856-412c-8ee1-4fa4576d2920




