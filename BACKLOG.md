# Backlog - Projet SI Java
# Produit - Application Mini-Jeux (MVP Pong)

## MVP

- [ ] US-01 Init repo + Gradle + structure
- [ ] US-02 Auth: register
- [ ] US-03 Auth: login
- [ ] US-04 Ressource métier 1: CRUD
- [ ] US-05 Ressource métier 2: CRUD (liée à ressource 1)
- [ ] US-06 Filtre / recherche simple


Ce document recense les 15 User Stories (US) nécessaires pour le MVP de l'application, avec un focus sur le jeu Pong (limite de 3 min).


## 🎮 Catégorie : Joueur - Le Jeu (Pong)

### US-01 : Lancer une partie rapide
**En tant que** joueur,
**Je veux** cliquer sur "Jouer" au Pong et que la partie se lance immédiatement contre une IA,
**Afin de** ne pas perdre de temps.

**Critères d'acceptation :**
- [ ] Un bouton "Jouer" est bien visible sur la page du jeu.
- [ ] Au clic, la zone de jeu s'affiche et la balle se lance après un décompte (ex: 3 secondes).
- [ ] La partie s'arrête automatiquement au bout de **3 minutes**.
- [ ] La partie s'arrête si un joueur atteint le score maximum (ex: 11 points) avant la fin du chrono.

### US-02 : Choisir la difficulté de l'IA
**En tant que** joueur,
**Je veux** pouvoir choisir entre un niveau "Facile" et "Difficile",
**Afin de** adapter le challenge à mon niveau.

**Critères d'acceptation :**
- [ ] Un sélecteur (menu déroulant ou boutons) est présent avant le lancement.
- [ ] En mode "Facile", la raquette de l'IA est plus lente que celle du joueur.
- [ ] En mode "Difficile", l'IA suit la balle avec une vitesse égale ou supérieure à celle du joueur.

### US-03 : Consulter les règles du jeu
**En tant que** nouveau joueur,
**Je veux** voir les commandes avant de jouer,
**Afin de** ne pas être perdu.

**Critères d'acceptation :**
- [ ] Un encart "Comment jouer ?" est visible sur la page d'accueil du jeu.
- [ ] Les touches (ex: Flèche Haut / Flèche Bas) sont indiquées graphiquement.
- [ ] L'objectif (marquer des points, limite de temps) est expliqué en une phrase simple.

### US-04 : Mettre le jeu en pause
**En tant que** joueur,
**Je veux** pouvoir figer la partie,
**Afin de** gérer une interruption imprévue.

**Critères d'acceptation :**
- [ ] L'appui sur la touche "P" ou "Espace" fige la balle et les raquettes.
- [ ] Le compte à rebours (3 min) se fige également.
- [ ] Un écran de superposition (overlay) affiche "PAUSE" avec un bouton "Reprendre".

### US-05 : Voir le classement général (Leaderboard)
**En tant que** joueur compétitif,
**Je veux** voir le top 10 des meilleurs scores,
**Afin de** me motiver à battre les autres.

**Critères d'acceptation :**
- [ ] Une table affiche les 10 meilleurs scores enregistrés en base de données.
- [ ] Les colonnes affichées sont : Rang, Pseudo, Score, Date.
- [ ] Le classement est trié par score décroissant.

---

## 👤 Catégorie : Joueur - Compte & Profil

### US-06 : Création de compte (Inscription)
**En tant que** visiteur,
**Je veux** m'inscrire avec email et mot de passe,
**Afin de** sauvegarder mes scores.

**Critères d'acceptation :**
- [ ] Le formulaire demande : Email, Pseudo, Mot de passe, Confirmation Mot de passe.
- [ ] Le système vérifie que l'email et le pseudo sont uniques.
- [ ] Un message d'erreur clair s'affiche si le format de l'email est invalide.
- [ ] Le mot de passe est stocké de manière chiffrée (hachée) en base de données.

### US-07 : Connexion sécurisée
**En tant que** membre,
**Je veux** me connecter à mon compte,
**Afin d'** accéder à mon espace personnel.

**Critères d'acceptation :**
- [ ] Si l'email ou le mot de passe est incorrect, un message générique "Identifiants invalides" apparaît.
- [ ] Une fois connecté, le menu change pour afficher "Mon Profil" et "Déconnexion".
- [ ] La session reste active après rafraîchissement de la page.

### US-08 : Historique personnel
**En tant que** joueur connecté,
**Je veux** voir mes dernières parties,
**Afin de** suivre ma progression.

**Critères d'acceptation :**
- [ ] La page de profil affiche une liste des 5 à 10 dernières parties jouées.
- [ ] Chaque ligne indique : Nom du jeu, Score final, Résultat (Victoire/Défaite).
- [ ] La liste se met à jour immédiatement après la fin d'une partie.

### US-09 : Modification du profil
**En tant que** joueur,
**Je veux** changer mon pseudo ou avatar,
**Afin de** personnaliser mon identité.

**Critères d'acceptation :**
- [ ] Un formulaire permet de modifier le pseudo.
- [ ] Le changement est répercuté immédiatement sur le header de l'application.
- [ ] L'utilisateur doit confirmer son mot de passe actuel pour valider.

### US-10 : Suppression de compte (RGPD)
**En tant que** joueur,
**Je veux** supprimer mon compte,
**Afin de** retirer mes données de la plateforme.

**Critères d'acceptation :**
- [ ] Un bouton "Supprimer mon compte" est présent dans les paramètres.
- [ ] Une fenêtre de confirmation (pop-up) demande une validation ultime.
- [ ] Une fois validé, l'utilisateur est déconnecté et ses données personnelles sont anonymisées ou effacées.

---

## 💼 Catégorie : Manager & Admin (Back-Office)

### US-11 : Gestion des utilisateurs (Support)
**En tant que** manager,
**Je veux** envoyer un mail de réinitialisation de mot de passe,
**Afin d'** aider un utilisateur bloqué.

**Critères d'acceptation :**
- [ ] Le manager voit une liste paginée de tous les utilisateurs.
- [ ] Un champ de recherche permet de trouver un user par son email.
- [ ] Un bouton "Reset Password" déclenche l'envoi d'un email contenant un lien de réinitialisation.

### US-12 : Modération des joueurs (Ban)
**En tant que** manager,
**Je veux** bannir un utilisateur,
**Afin de** protéger la communauté.

**Critères d'acceptation :**
- [ ] Un "toggle" (interrupteur) Actif/Banni est présent sur la fiche de chaque utilisateur.
- [ ] Si un utilisateur banni tente de se connecter, un message indique "Votre compte a été suspendu".

### US-13 : Administration des jeux (On/Off)
**En tant qu'** administrateur,
**Je veux** activer ou désactiver un jeu,
**Afin de** gérer le catalogue sans redéployer le code.

**Critères d'acceptation :**
- [ ] Une page admin liste tous les mini-jeux installés.
- [ ] Chaque jeu a un statut modifiable (Visible / Caché).
- [ ] Si le jeu "Pong" est passé en "Caché", il disparaît de la page d'accueil des joueurs.

---

## 💰 Catégorie : Commercial & Business

### US-14 : Affichage des publicités
**En tant que** commerciale,
**Je veux** afficher des bannières pub,
**Afin de** monétiser l'application.

**Critères d'acceptation :**
- [ ] Une zone de format standard (ex: 300x250px) est réservée à côté du jeu.
- [ ] La publicité charge un contenu externe (image/iframe).
- [ ] La publicité ne doit pas se superposer sur la zone de jeu active.

### US-15 : Tableau de bord des performances (Analytics)
**En tant que** commerciale,
**Je veux** voir les statistiques d'usage,
**Afin de** mieux vendre les espaces pubs.

**Critères d'acceptation :**
- [ ] Un dashboard affiche : Nombre de parties lancées aujourd'hui, Jeu le plus joué.
- [ ] Les données sont présentées graphiquement.
- [ ] Les données sont actualisées au moins une fois par jour.
- [ ] Swagger / OpenAPI
- [ ] Pagination + tri
- [ ] Docker Compose
- [ ] CI build + tests