---
theme: seriph
background: https://images.unsplash.com/photo-1550745165-9bc0b252726f?ixlib=rb-4.0.3&auto=format&fit=crop&w=2000&q=80
title: Projet SI - Plateforme de Mini-Jeux
info: |
  Présentation du projet de système d'information.
  Plateforme de mini-jeux 1v1 en Java.
class: text-center
highlighter: shiki
drawings:
  persist: false
transition: slide-up
mdc: true
---

# Projet SI : Plateforme de Mini-Jeux 1v1

Création d'une plateforme compétitive avec gestion de sessions et scores.

<div class="pt-12">
  <span @click="$slidev.nav.next" class="px-3 py-2 rounded cursor-pointer border border-white" hover="bg-white bg-opacity-20">
    Commencer la présentation <carbon:arrow-right class="inline"/>
  </span>
</div>

---
layout: center
class: text-center
---

# L'Équipe (Groupe 1)

Une équipe de 4 personnes dédiée au succès du projet

<div class="grid grid-cols-4 gap-4 mt-8">
  <div v-click class="p-4 border border-gray-300 rounded-lg bg-gray-50/10">
    <div class="text-3xl mb-2">🧑‍💼</div>
    <div class="font-bold">Paul LEBLANC</div>
    <div class="text-sm opacity-75">Product Owner</div>
  </div>
  <div v-click class="p-4 border border-gray-300 rounded-lg bg-gray-50/10">
    <div class="text-3xl mb-2">👨‍💻</div>
    <div class="font-bold">Aymeric BARRETO</div>
    <div class="text-sm opacity-75">Lead Developer</div>
  </div>
  <div v-click class="p-4 border border-gray-300 rounded-lg bg-gray-50/10">
    <div class="text-3xl mb-2">👨‍💻</div>
    <div class="font-bold">Raphael BRETON</div>
    <div class="text-sm opacity-75">Développeur Back</div>
  </div>
  <div v-click class="p-4 border border-gray-300 rounded-lg bg-gray-50/10">
    <div class="text-3xl mb-2">🕵️‍♂️</div>
    <div class="font-bold">Kanisvaran KANAGALINGAM</div>
    <div class="text-sm opacity-75">Assurance Qualité (QA)</div>
  </div>
</div>

---
layout: center
class: text-center
---

# 1. Vision et Produit
**Présenté par Paul LEBLANC (PO)**

---
layout: two-cols
layoutClass: gap-16
transition: slide-left
---

# 🎯 Le Problème & L'Opportunité

Les temps morts sociaux manquent souvent d'activités engageantes, rapides et accessibles.

<v-clicks>

- **Le constat** : L'ennui dans les files d'attente, les transports, ou entre amis.
- **Le besoin** : Des jeux courts (1 à 3 minutes), sans installation complexe.
- **Le défi** : Proposer une compétition saine et immédiate.

</v-clicks>

::right::

<div v-click class="mt-8 p-6 bg-blue-500/20 border-l-4 border-blue-500 rounded">
  <h3>Notre Solution 💡</h3>
  <p class="mt-4">Une plateforme web de mini-jeux 1v1 qui permet une connexion instantanée pour défier ses amis ou des inconnus.</p>
</div>

---
transition: slide-up
---

# 👥 Cible et Fonctionnalités

## Pour qui ?
Une cible très large :
- Joueurs occasionnels cherchant à passer le temps.
- Esprits compétitifs aimant les jeux de réflexes.
- Nostalgiques des jeux d'arcade simples et efficaces.

## Fonctionnalités MVP 🚀
<v-clicks>

1. **Matchmaking & Sessions** : Génération de code unique pour inviter un ami.
2. **Gestion en Temps Réel** : Suivi des actions et de l'état du mini-jeu.
3. **Système de Score** : Persistance des résultats et statistiques.
4. **Architecture Évolutive** : Facilité d'ajout de nouveaux mini-jeux.

</v-clicks>

---
layout: center
class: text-center
---

# 2. Architecture & Technologies
**Présenté par Aymeric BARRETO (Lead Dev)**

---
layout: two-cols
layoutClass: gap-8
transition: slide-left
---

# 🛠️ Stack Technologique

Nous avons fait le choix d'un socle robuste et moderne pour le backend.

<div class="mt-4 space-y-4">
  <div v-click class="flex items-center gap-4">
    <div class="w-12 h-12 flex items-center justify-center bg-white rounded p-1"><img src="https://upload.wikimedia.org/wikipedia/fr/2/2e/Java_Logo.svg" /></div>
    <div><b>Java 21</b> : Puissance et nouveautés.</div>
  </div>
  <div v-click class="flex items-center gap-4">
    <div class="w-12 h-12 flex items-center justify-center bg-white rounded p-1"><img src="https://upload.wikimedia.org/wikipedia/commons/4/44/Spring_Framework_Logo_2018.svg" /></div>
    <div><b>Spring Boot 3</b> : Rapidité de développement d'API.</div>
  </div>
  <div v-click class="flex items-center gap-4">
    <div class="w-12 h-12 flex items-center justify-center bg-white rounded p-1"><img src="https://devicons.github.io/devicon/devicon.git/icons/gradle/gradle-plain.svg" /></div>
    <div><b>Gradle</b> : Gestion des dépendances souple.</div>
  </div>
</div>

::right::

<div class="mt-12 space-y-4">
  <div v-click class="flex items-center gap-4">
    <div class="w-12 h-12 flex items-center justify-center bg-white rounded p-1"><img src="https://upload.wikimedia.org/wikipedia/commons/2/29/Postgresql_elephant.svg" /></div>
    <div><b>PostgreSQL</b> : Fiabilité des données.</div>
  </div>
  <div v-click class="flex items-center gap-4">
    <div class="w-12 h-12 flex items-center justify-center bg-white rounded p-1"><img src="https://www.docker.com/wp-content/uploads/2022/03/Moby-logo.png" /></div>
    <div><b>Docker</b> : Conteneurisation.</div>
  </div>
</div>

---
transition: fade-out
---

# 📐 Clean Architecture

Nous appliquons les principes de la Clean Architecture pour découpler l'infrastructure de la logique métier (Domain).

<div class="flex justify-center mt-8" v-click>

```mermaid {scale: 0.9}
graph TD
    A[Controllers API REST] -->|utilise| B[Services Use Cases]
    B -->|manipule| C((Domain Models))
    D[Repositories JPA/Hibernate] -.->|implémente interface de| C
    B -->|appelle interface de| D
    
    style A fill:#f9f,stroke:#333,stroke-width:2px
    style B fill:#bbf,stroke:#333,stroke-width:2px
    style C fill:#dfd,stroke:#333,stroke-width:4px
    style D fill:#fdd,stroke:#333,stroke-width:2px
```

</div>

<div v-click class="mt-4 text-center text-sm opacity-80 border-t border-gray-500 pt-4">
  Le <b>Domaine</b> ne dépend de rien. L'<b>Infrastructure</b> (BDD, API) dépend du Domaine.
</div>

---
layout: center
class: text-center
---

# 3. Base de Données et Déploiement
**Présenté par Raphael BRETON (Développeur Back)**

---
layout: two-cols
layoutClass: gap-8
transition: slide-up
---

# 🗄️ Modèle de Données

Conçu pour gérer plusieurs jeux, des sessions, et des joueurs uniques ou anonymes.

<v-clicks>

- `Game` : Le catalogue des mini-jeux.
- `GameSession` : Instance d'une partie (en cours, terminée).
- `User` : Comptes joueurs inscrits.
- `SessionPlayer` : Lien entre un joueur et une session.
- `Score` : Résultat final d'une partie.

</v-clicks>

::right::

<div class="mt-4" v-click>

```mermaid {scale: 0.75}
erDiagram
    USER ||--o{ SESSION_PLAYER : "participe via"
    USER ||--o{ SCORE : "obtient"
    GAME ||--o{ GAME_SESSION : "est joué dans"
    GAME_SESSION ||--|{ SESSION_PLAYER : "contient"
    GAME_SESSION ||--o{ SCORE : "génère"
```

</div>

---
transition: slide-left
---

# 🐳 Environnement Docker & BDD

Afin de simplifier l'installation pour tout développeur (et la CI), Postgres tourne sous **Docker**.

<div class="grid grid-cols-3 gap-4 mt-8">
  <div v-click class="p-4 bg-gray-50/10 rounded shadow text-center border border-gray-500">
    <div class="text-xl font-bold mb-2">1. Docker-Compose</div>
    <p class="text-sm opacity-80">Lance le service DB de façon isolée (port interne redirigé).</p>
    <code class="text-xs mt-4 block bg-gray-900 border border-gray-600 p-2 rounded">docker-compose up -d</code>
  </div>
  <div v-click class="flex items-center justify-center">
    <carbon:arrows-horizontal class="text-6xl text-gray-400" />
  </div>
  <div v-click class="p-4 bg-gray-50/10 rounded shadow text-center border border-gray-500">
    <div class="text-xl font-bold mb-2">2. Application Spring</div>
    <p class="text-sm opacity-80">Se connecte via JDBC (<code class="text-xs text-blue-300">application.yml</code>) dynamiquement.</p>
    <code class="text-xs mt-4 block bg-gray-900 border border-gray-600 p-2 rounded">jdbc:postgresql://localhost...</code>
  </div>
</div>

<div v-click class="mt-12 p-4 border-l-4 border-green-500 bg-green-500/20 rounded">
  🚀 <b>Avantage majeur :</b> Plus de problème de configuration locale. La base est identique pour tous.
</div>

---
layout: center
class: text-center
---

# 4. Qualité, Tests et Workflow
**Présenté par Kanisvaran KANAGALINGAM (QA)**

---
layout: two-cols
layoutClass: gap-8
transition: slide-up
---

# 🧪 Qualité et Tests (JUnit 5)

La fiabilité de l'API est critique pour une expérience multijoueur fluide.

<v-clicks>

- **Tests du Domaine** : Vérification des règles métiers pures, sans contexte Spring (ultra-rapide).
- **Tests d'Intégration** : Validation des interactions avec la base PostgreSQL.
- **Tests Contrôleurs** : Mocking des services HTTP pour garantir le bon format des appels.

</v-clicks>

::right::

<div class="mt-8" v-click>

```java {all|2|4-5|7-8|all}
@Test
void shouldCreateScoreSuccessfully() {
    // Arrange
    Score score = new Score(session, player, 1500);
    
    // Act
    Score saved = scoreRepository.save(score);
    
    // Assert
    assertNotNull(saved.getId());
    assertEquals(1500, saved.getPoints());
}
```

</div>

---
transition: fade-out
---

# 🔄 Workflow Git collaboratif

Nous suivons le standard **GitFlow** simplifié pour assurer un code stable.

<div class="flex justify-center mt-2" v-click>

```mermaid {scale: 0.8}
gitGraph
    commit
    branch develop
    checkout develop
    commit
    branch feature/US-12
    checkout feature/US-12
    commit id: "add Score entity"
    commit id: "add Score repo"
    checkout develop
    merge feature/US-12 tag: "PR Merged"
    checkout main
    merge develop tag: "v1.0.0 MVP"
```

</div>

<div class="mt-2 grid grid-cols-2 gap-4 text-sm" v-click>
  <div class="p-3 bg-gray-50/10 rounded border border-gray-500">
    <b>Branches</b><br>
    🔹 <code>main</code> : Code de production stable<br>
    🔹 <code>develop</code> : Intégration continue<br>
    🔹 <code>feature/*</code> : 1 User Story = 1 branche
  </div>
  <div class="p-3 bg-gray-50/10 rounded border border-gray-500">
    <b>Règles strictes</b><br>
    🔸 Pull Request obligatoire vers <code>develop</code><br>
    🔸 Code Review par un membre de l'équipe<br>
    🔸 Lancement des tests avant le merge
  </div>
</div>

---
layout: center
class: text-center
---

# Merci de votre attention !

Avez-vous des questions ?<br>
Prêt pour une démonstration ? 🎮
