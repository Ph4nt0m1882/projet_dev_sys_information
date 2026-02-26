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

**Note :** Pour le MVP, la pause n'est active que lors des parties contre l'IA (PvE).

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


## 👥 Acteurs du Système 



## 📋 Table des matières

1. [Vue d'ensemble](#-vue-densemble)
2. [Acteurs internes](#-acteurs-internes)
3. [Acteurs externes](#-acteurs-externes)
4. [Diagramme de cas d'utilisation](#-diagramme-de-cas-dutilisation)
5. [Matrice acteurs-objectifs-permissions](#-matrice-acteurs-objectifs-permissions)

---

## 🎯 Vue d'ensemble

![image](https://image2url.com/r2/default/images/1770720887333-95d8bc5a-325c-4250-82ff-5e3b1bf82590.png)


> **Note :** Le système distingue deux catégories d'acteurs : les acteurs internes (utilisateurs et staff) et les acteurs externes (partenaires commerciaux).

---

## 🏢 Acteurs internes

### 👤 Visiteur

**Statut :** Non authentifié  
**Niveau d'accès :** Public

#### Description
Utilisateur non authentifié accédant à la plateforme afin de la découvrir. Il représente le premier point de contact avec le système.

#### Caractéristiques
- ✅ Accès limité aux pages publiques
- ✅ Consultation des règles et de la documentation
- ✅ Possibilité de créer un compte
- ✅ Transition vers le rôle "Joueur" après inscription

#### Objectifs principaux
- Découvrir la plateforme et ses fonctionnalités
- Comprendre les règles du jeu
- S'inscrire pour accéder aux jeux

---

### 🎮 Joueur

**Statut :** Authentifié  
**Niveau d'accès :** Utilisateur standard

#### Description
Utilisateur authentifié accédant aux fonctionnalités de jeu et à la gestion de son compte. C'est l'acteur principal et le plus nombreux de la plateforme.

#### Caractéristiques
- ✅ Accès complet aux mini-jeux disponibles
- ✅ Gestion autonome de son profil
- ✅ Consultation de ses statistiques personnelles
- ✅ Interaction avec le leaderboard global
- ✅ Historique complet de ses parties

#### Objectifs principaux
- Jouer aux différents mini-jeux
- Progresser et améliorer ses performances
- Se comparer aux autres joueurs
- Gérer son compte et ses préférences

---

### 🛠️ Manager

**Statut :** Staff / Modérateur  
**Niveau d'accès :** Gestion communauté

#### Description
Acteur en charge de la modération et du support des utilisateurs. Il assure le bon fonctionnement de la communauté et veille au respect des règles.

#### Caractéristiques
- ✅ Supervision des utilisateurs et de leurs activités
- ✅ Gestion des incidents et des signalements
- ✅ Application des sanctions (bannissement)
- ✅ Assistance et support aux joueurs
- ✅ Réinitialisation des mots de passe

#### Objectifs principaux
- Maintenir un environnement de jeu sain
- Résoudre les problèmes des utilisateurs
- Appliquer les règles de la plateforme
- Assurer le support utilisateur

---

### ⚙️ Administrateur

**Statut :** Super admin  
**Niveau d'accès :** Administration complète

#### Description
Acteur responsable de l'administration fonctionnelle et technique de la plateforme. Il possède les droits les plus élevés et contrôle l'ensemble du système.

#### Caractéristiques
- ✅ Contrôle total de la plateforme
- ✅ Gestion du catalogue de jeux (activation/désactivation)
- ✅ Configuration de la visibilité des jeux
- ✅ Accès aux statistiques globales et métriques
- ✅ Configuration système avancée

#### Objectifs principaux
- Administrer techniquement la plateforme
- Optimiser l'offre de jeux
- Analyser les performances globales
- Gérer la configuration système

---

## 🌐 Acteurs externes

### 💼 Sponsor (Commercial)

**Statut :** Partenaire externe  
**Niveau d'accès :** Analytics & Publicité

#### Description
Entité externe intervenant dans la monétisation de la plateforme via la diffusion de contenus publicitaires et l'analyse de statistiques. Représente un partenaire commercial stratégique.

#### Caractéristiques
- ✅ Fourniture de contenus publicitaires
- ✅ Accès aux métriques de diffusion
- ✅ Analyse des performances de campagnes
- ✅ Relation contractuelle avec la plateforme
- ✅ Interface dédiée aux statistiques

#### Objectifs principaux
- Maximiser la visibilité de ses publicités
- Analyser le ROI de ses campagnes
- Optimiser ses investissements publicitaires
- Monétiser la plateforme

---

## 🔄 Diagramme de cas d'utilisation

![Diagramme](https://image2url.com/r2/default/images/1770719560547-b5e0f0dd-6485-4b3d-9acb-56486fe5e805.png)



## 📊 Matrice acteurs-objectifs-permissions

### Tableau récapitulatif

| Acteur | Type | Objectifs | Permissions principales |
|:------:|:----:|:----------|:------------------------|
| 👤 **Visiteur** | 🏢 Interne | Découvrir la plateforme | • Landing page<br>• Règles du jeu<br>• Inscription<br>• Connexion |
| 🎮 **Joueur** | 🏢 Interne | Jouer et suivre sa progression | • Tous les mini-jeux<br>• Leaderboard<br>• Gestion profil<br>• Historique parties<br>• Déconnexion |
| 🛠️ **Manager** | 🏢 Interne | Gérer la communauté | • Liste utilisateurs<br>• Reset mot de passe<br>• Bannissement/Débannissement |
| ⚙️ **Administrateur** | 🏢 Interne | Administrer la plateforme | • Gestion catalogue jeux<br>• Configuration visibilité<br>• Statistiques globales<br>• Administration système |
| 💼 **Sponsor** | 🌐 Externe | Monétiser la plateforme | • Upload publicités<br>• Analytics détaillées<br>• Performances campagnes |

### Détail des permissions par niveau

#### 🔓 Niveau Public (Visiteur)
```
✅ Consultation pages publiques
✅ Lecture documentation
✅ Création de compte
✅ Authentification
❌ Accès aux jeux
❌ Gestion utilisateurs
```

#### 🔐 Niveau Utilisateur (Joueur)
```
✅ Toutes permissions Visiteur
✅ Accès complet aux jeux
✅ Gestion profil personnel
✅ Consultation statistiques personnelles
✅ Interaction leaderboard
❌ Actions de modération
❌ Administration système
```

#### 🛡️ Niveau Modérateur (Manager)
```
✅ Toutes permissions Joueur
✅ Vue d'ensemble utilisateurs
✅ Gestion des comptes utilisateurs
✅ Actions de modération
✅ Support utilisateur
❌ Gestion catalogue jeux
❌ Configuration système
```

#### 👑 Niveau Administrateur
```
✅ Toutes permissions Manager
✅ Gestion complète du catalogue
✅ Configuration système
✅ Statistiques globales
✅ Administration technique
✅ Contrôle total
```

#### 💼 Niveau Partenaire (Sponsor)
```
✅ Interface dédiée publicité
✅ Upload contenus publicitaires
✅ Analytics de diffusion
✅ Métriques de performance
❌ Accès aux jeux
❌ Gestion utilisateurs
❌ Administration plateforme
```

---

## 📌 Compléments

### Hiérarchie des rôles

![image](https://image2url.com/r2/default/images/1770721008986-f06009e7-662d-428f-89ef-99fb97ef3789.png)

### Notes importantes

> **💡 Évolution des rôles**  
> Un Visiteur devient Joueur après inscription. L'attribution des rôles Manager et Administrateur se fait par promotion interne.

> **🔒 Sécurité**  
> Chaque niveau hérite des permissions du niveau inférieur, avec des restrictions supplémentaires pour préserver la sécurité du système.

> **🤝 Partenariats**  
> Le rôle Sponsor est géré via des contrats commerciaux distincts et ne fait pas partie de la hiérarchie interne.


---

# Issue

Ce document recense l'ensemble des tâches techniques nécessaires au développement du MVP.
**Estimation totale : ~96 heures**

| ID | Prio | Phase | Titre de la Tâche | Description Technique / Critères de réalisation | Est. |
| :--- | :---: | :--- | :--- | :--- | :---: |
| **I-01** | P1 | 1. Infra | Initialiser le repo Git | Créer l'arborescence (src, public, docs), ajouter `.gitignore` (node_modules, .env), créer le `README.md`. | 1h |
| **I-02** | P1 | 1. Infra | Configurer le serveur | Init projet (npm/pip), installer Framework (Express/FastAPI), configurer le Linter (ESLint/Pylint). | 2h |
| **I-03** | P1 | 1. Infra | Modéliser la BDD (MCD) | Définir les schémas : `User` (id, email, pwd, role), `Game` (id, type), `Score` (user_id, game_id, value, date). | 2h |
| **I-04** | P1 | 1. Infra | Scripts de migration DB | Créer les scripts SQL/NoSQL pour générer les tables. Configurer la connexion DB dans le code serveur. | 2h |
| **I-05** | P1 | 1. Infra | API : POST /register | Validation regex email. Vérification unicité pseudo/email. Hashage MDP (bcrypt/argon2). Return 201. | 3h |
| **I-06** | P1 | 1. Infra | API : POST /login | Vérifier user exist + compare hash. Génération Token JWT (avec expiration). Return Token. | 3h |
| **I-07** | P1 | 1. Infra | Middleware Auth | Créer middleware qui intercepte requêtes, décode header `Authorization: Bearer`, injecte `user` dans request. | 2h |
| **I-08** | P1 | 1. Infra | Routing Frontend | Installer Router. Définir routes: `/`, `/login`, `/register`, `/game`, `/profile`. | 2h |
| **I-09** | P1 | 1. Infra | Page Inscription | Formulaire HTML/CSS. Gestion état (useState). Appel Axios/Fetch vers API. Gestion erreurs UI. | 3h |
| **I-10** | P1 | 1. Infra | Page Connexion | Formulaire login. Stockage Token (LocalStorage/Cookie). Redirection vers `/game` si succès. | 2h |
| **I-11** | P2 | 1. Infra | Persistance Session | Vérifier présence Token au chargement app. Si valide, set user context. Sinon, redirect login. | 1h |
| **I-12** | P2 | 1. Infra | Navbar dynamique | Créer composant Nav. Afficher liens différents selon état `isLogged` (ex: Logout vs Login). | 2h |
| **I-13** | P1 | 2. Jeu | Setup Canvas & Loop | Créer balise `<canvas>`. Implémenter `requestAnimationFrame`. Fonctions `update()` et `draw()`. | 2h |
| **I-14** | P1 | 2. Jeu | Dessin Statique | Dessiner fond noir, ligne médiane pointillée, scores (0-0) en haut. | 1h |
| **I-15** | P1 | 2. Jeu | Raquette Joueur | Objet `Paddle` {x, y, w, h}. EventListener `keydown`/`keyup` pour modifier `y`. Bornes terrain. | 2h |
| **I-16** | P1 | 2. Jeu | Physique Balle | Objet `Ball` {x, y, dx, dy, radius}. Update `x+=dx`, `y+=dy`. Rebond murs haut/bas (`dy = -dy`). | 3h |
| **I-17** | P1 | 2. Jeu | Collisions Raquettes | Détection AABB (Axis-Aligned Bounding Box) entre Balle et Rectangles Raquettes. Inverser `dx`. | 3h |
| **I-18** | P1 | 2. Jeu | IA Facile | Raquette droite suit `ball.y` avec vitesse réduite (`speed * 0.5`) + légère latence. | 2h |
| **I-19** | P2 | 2. Jeu | IA Difficile | Raquette droite suit `ball.y` avec vitesse max. Optionnel : calcul trajectoire prédictive. | 2h |
| **I-20** | P1 | 2. Jeu | Points & Reset | Si `ball.x < 0` (IA marque), scoreIA++. Si `ball.x > width` (Joueur marque). Reset balle au centre. | 2h |
| **I-21** | P1 | 2. Jeu | Timer 3 minutes | `setInterval` ou calcul delta time. Afficher décompte. Stop Loop quand timer = 0. | 1h |
| **I-22** | P2 | 2. Jeu | Écran Game Over | Overlay fin de partie. Affiche "Victoire/Défaite". Bouton "Rejouer" (reload scene). | 1h |
| **I-23** | P2 | 2. Jeu | Système de Pause | Flag `isPaused`. Si true, stop update() mais continue draw() avec texte "PAUSE". Key Listener "P". | 2h |
| **I-24** | P3 | 2. Jeu | Audio FX | Charger fichiers .mp3/.wav. `audio.play()` sur collision, but, et fin de match. | 2h |
| **I-25** | P1 | 3. User | API : POST /scores | Reçoit `{game: 'pong', score: 10}`. Récupère user ID via Token. Insert en DB. | 2h |
| **I-26** | P1 | 3. User | Sécurité Score | Vérifier côté serveur que le score est réaliste par rapport au temps de jeu (anti-cheat basique). | 2h |
| **I-27** | P1 | 3. User | Liaison Front-Back | À la fin du timer (Game Over), déclencher appel API `POST /scores` automatiquement. | 1h |
| **I-28** | P2 | 3. User | API : GET /leaderboard | Query DB : `SELECT * FROM scores ORDER BY value DESC LIMIT 10`. Join avec table User pour pseudo. | 1h |
| **I-29** | P2 | 3. User | API : GET /history | Query DB : `SELECT * FROM scores WHERE user_id = ? ORDER BY date DESC LIMIT 5`. | 1h |
| **I-30** | P2 | 3. User | UI Tableau Scores | Composant générique pour afficher une liste de scores (HTML Table ou Flexbox Grid). | 2h |
| **I-31** | P2 | 3. User | Leaderboard Home | Intégrer le composant UI Tableau sur la Home avec données du `GET /leaderboard`. | 1h |
| **I-32** | P2 | 3. User | Page Profil | Fetch `/me` + `/history`. Afficher Avatar (placeholder), Pseudo, Email, et tableau historique. | 3h |
| **I-33** | P3 | 3. User | Update Profil | Formulaire modif pseudo/avatar. API `PUT /user`. Gestion upload image ou choix avatar prédéfini. | 3h |
| **I-34** | P3 | 3. User | Delete Account | API `DELETE /user`. Soft delete ou Hard delete. Supprimer token côté client et redirect home. | 2h |
| **I-35** | P2 | 4. Admin | Middleware Admin | Vérifier rôle user (`role === 'admin'`) dans le Token. Bloquer accès routes `/admin` sinon. | 1h |
| **I-36** | P2 | 4. Admin | Layout Admin | Créer structure page admin (Sidebar navigation + Zone contenu). Route protégée. | 2h |
| **I-37** | P2 | 4. Admin | API : Users List | Route `GET /admin/users`. Retourner JSON avec pagination (page, limit). | 2h |
| **I-38** | P2 | 4. Admin | Page Users Admin | Fetch users. Afficher tableau (ID, Pseudo, Email, Role, Status). Input recherche. | 3h |
| **I-39** | P3 | 4. Admin | API Actions Admin | `POST /admin/ban/:id` (set status=banned). `POST /admin/reset/:id` (trigger email logic). | 2h |
| **I-40** | P3 | 4. Admin | UI Actions Admin | Ajouter boutons "Ban" et "Reset" dans le tableau users. Confirmation JS (`confirm()`). | 1h |
| **I-41** | P3 | 4. Admin | API Stats | Agrégation DB : Count total games, Count users, Top game played. | 2h |
| **I-42** | P3 | 4. Admin | Page Analytics | Intégrer `Chart.js` ou `Recharts`. Afficher courbe inscriptions et camembert jeux. | 3h |
| **I-43** | P3 | 4. Admin | Feature Flipping | Table `GameConfigs`. API pour changer status `isActive`. Front masque jeu si `isActive=false`. | 1h |
| **I-44** | P3 | 4. Admin | Encart Pub | Créer container CSS fixe (ex: 300x250). Insérer image placeholder ou script Google Ads. | 1h |
| **I-45** | P1 | 5. DevOps | Variables Env | Configurer `.env.development` et `.env.production` (URL API, Secret Keys). | 1h |
| **I-46** | P2 | 5. DevOps | Pipeline CI/CD | Configurer `.gitlab-ci.yml` ou GitHub Actions. Etapes : Install -> Lint -> Build. | 4h |
| **I-47** | P2 | 5. DevOps | Staging | Configurer déploiement auto sur branche `develop` vers serveur de test (ex: Vercel/Heroku/VPS). | 2h |
| **I-48** | P1 | 5. DevOps | Tests Manuels | Check-list : Inscription, Login, Jeu 3 min, Score sauvegardé, Admin access. | 4h |
| **I-49** | P2 | 5. DevOps | Responsive | CSS Media Queries. Vérifier layout sur largeur 375px (Mobile). Ajuster taille Canvas. | 4h |
| **I-50** | P3 | 5. DevOps | SEO Basic | Ajouter `<meta name="description">`, `<title>` dynamique. `robots.txt`. | 2h |

---

## Definition of Done (DoD)

Chaque User Story (US) doit respecter les critères suivants pour être considérée comme terminée :
- [ ] **Tests Unitaires (TU) validés** : Chaque fonctionnalité doit être couverte par des tests unitaires passant avec succès.
- [ ] Le code respecte les standards (Linter).
- [ ] Les critères d'acceptation sont validés.