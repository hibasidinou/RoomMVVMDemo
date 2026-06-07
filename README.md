# RoomMVVMDemo - Application Android Bloc-notes

## Description
`RoomMVVMDemo` est un projet pédagogique illustrant les bonnes pratiques de développement Android moderne. L'application permet aux utilisateurs d'ajouter des notes, de les visualiser dans une liste (RecyclerView) et de les supprimer individuellement ou en masse, avec une persistance garantie par **Room Database**.

## Architecture
Le projet suit strictement le modèle **MVVM** pour assurer une séparation claire des responsabilités :
* **Model (data/local) :** Représenté par l'entité `Note`, le DAO et la base de données Room.
* **Repository (data/) :** Centralise la logique d'accès aux données et gère l'exécution des requêtes sur un thread d'arrière-plan via `ExecutorService`.
* **ViewModel (viewmodel/) :** Maintient l'état de l'écran, survit aux changements de configuration (rotation) et expose les données via `LiveData`.
* **View (ui/) :** `MainActivity` et `NoteAdapter` gèrent l'interaction utilisateur et l'affichage des données.

## Fonctionnalités
* **Ajout de notes :** Saisie via des champs de texte.
* **Persistance :** Sauvegarde locale SQLite via Room.
* **Interface Réactive :** Mise à jour automatique de la liste via `LiveData`.
* **Suppression :** Support du clic long pour supprimer une note spécifique ou bouton dédié pour tout supprimer.
* **Performance :** Utilisation de `RecyclerView` pour un affichage optimisé.



https://github.com/user-attachments/assets/7a42fcf4-ee95-4e36-8b0d-9b996296a131




## Prérequis
* Android Studio (version récente recommandée).
* SDK Android 24 minimum.
* Java 8+ pour le support des lambdas.

## Dépendances clés
Le projet utilise les bibliothèques AndroidX suivantes :
* **Room :** Pour la persistance (`room-runtime`, `room-compiler`, `room-livedata`).
* **Lifecycle :** Pour le `ViewModel` et `LiveData`.
* **UI :** `RecyclerView` et `CardView` pour la mise en page.

## Installation
1. Clonez ce dépôt.
2. Ouvrez le projet dans Android Studio.
3. Synchronisez les fichiers Gradle.
4. Lancez l'application sur un émulateur ou un appareil physique.

---
*Projet réalisé dans le cadre d'un laboratoire de développement Android.*
