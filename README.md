# Lab13mob - Application de Géolocalisation

Cette application Android permet de suivre la position GPS de l'appareil en temps réel, de l'enregistrer sur un serveur distant via une API PHP, et d'afficher les positions enregistrées sur une carte interactive (OpenStreetMap).

## Fonctionnalités

*   **Suivi GPS en temps réel** : Récupère la latitude, longitude, altitude et précision du signal.
*   **Synchronisation Serveur** : Envoie les coordonnées au serveur via des requêtes HTTP POST (Volley).
*   **Carte Interactive** : Affiche les marqueurs de position sur une carte utilisant la bibliothèque **OSMDroid**.
*   **Gestion des Permissions** : Demande dynamiquement l'accès à la localisation et à l'état du téléphone.

## Configuration Requise

### 1. Backend (PHP/MySQL)
L'application communique avec un serveur local (ex: WAMP, XAMPP).
*   **Dossier** : `map_project/`
*   **Fichiers attendus** :
    *   `createPosition.php` : Pour insérer une nouvelle position.
    *   `getPosition.php` : Pour récupérer la liste des positions.
*   **Base de données** : MySQL.

### 2. Configuration Android
*   **Adresse du serveur** : Par défaut réglée sur `10.0.2.2` (localhost pour l'émulateur Android).
*   **Sécurité réseau** : Un fichier `network_security_config.xml` est inclus pour autoriser le trafic en clair (HTTP) vers le serveur local.

## Bibliothèques utilisées

*   [OSMDroid](https://github.com/osmdroid/osmdroid) : Pour l'affichage des cartes OpenStreetMap.
*   [Volley](https://developer.android.com/training/volley) : Pour les communications réseau.

## Installation

1.  Cloner le projet.
2.  Ouvrir le dossier avec **Android Studio**.
3.  S'assurer que le serveur local est configuré avec les fichiers PHP requis.
4.  Lancer l'application sur un émulateur ou un appareil physique.



https://github.com/user-attachments/assets/af7bb2ba-7389-43bf-967a-6494a7fa2a2f
<img width="656" height="376" alt="1" src="https://github.com/user-attachments/assets/67b118e1-c86b-4148-896b-706c749da2f8" />









