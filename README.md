# Gestion des Étudiants - Android (SQLite)

## Description
Ce projet est une application Android simple permettant de gérer une liste d'étudiants à l'aide d'une base de données locale SQLite.

L'application permet de :
- Ajouter un étudiant
- Rechercher un étudiant par ID
- Supprimer un étudiant

---

## Technologies utilisées
- Java
- Android Studio
- SQLite (SQLiteOpenHelper)
- AndroidX

---

## Architecture du projet

Le projet est structuré en plusieurs packages :

- `classes` : contient la classe Etudiant (modèle)
- `util` : contient MySQLiteHelper (gestion base de données)
- `service` : contient EtudiantService (CRUD)
- `MainActivity` : interface utilisateur

---

## Fonctionnalités

### 1. Ajouter un étudiant

L'utilisateur saisit :
- Nom
- Prénom

Puis clique sur le bouton **Ajouter**.

Action :
- Insertion dans la base SQLite
- Message de confirmation affiché

---

### 2. Rechercher un étudiant

L'utilisateur saisit :
- ID de l'étudiant

Puis clique sur **Chercher**.

Résultat :
- Si trouvé → affichage du nom et prénom
- Sinon → message "Étudiant introuvable"

---

### 3. Supprimer un étudiant

L'utilisateur saisit :
- ID

Puis clique sur **Supprimer**.

Résultat :
- Suppression de l'étudiant
- Message de confirmation

---

## Captures d'écran

### Interface principale
![Interface](screenshots/interface.png)

### Ajout d'un étudiant
![Ajout](screenshots/ajout.png)

### Recherche d'un étudiant
![Recherche](screenshots/recherche.png)

### Suppression d'un étudiant
![Suppression](screenshots/suppression.png)

---

## Base de données

Nom : `ecole`

Table : `etudiant`

| Champ   | Type    | Description                  |
|--------|--------|------------------------------|
| id     | INTEGER | Clé primaire auto-incrément |
| nom    | TEXT    | Nom de l'étudiant           |
| prenom | TEXT    | Prénom de l'étudiant        |

---

## Exemple d'utilisation

1. Ajoutons un étudiant :
  <img width="355" height="752" alt="Capture d&#39;écran 2026-04-26 185354" src="https://github.com/user-attachments/assets/cbf4f5b3-e57d-43f7-8ea9-2cb5fc9c3648" />
  <img width="371" height="715" alt="Capture d&#39;écran 2026-04-26 185401" src="https://github.com/user-attachments/assets/15f2eaed-eb98-4f4f-8a96-5e091d21569f" />

2. Recherchons l'étudiant avec ID = 4
   <img width="380" height="736" alt="Capture d&#39;écran 2026-04-26 185414" src="https://github.com/user-attachments/assets/ac85fb19-66a2-421d-ab59-7324d0c7873f" />
   <img width="369" height="713" alt="Capture d&#39;écran 2026-04-26 185420" src="https://github.com/user-attachments/assets/37c2cb57-91e8-475b-a458-ce23202d9e85" />

4. Supprimons un étudiant
   <img width="381" height="727" alt="Capture d&#39;écran 2026-04-26 185430" src="https://github.com/user-attachments/assets/95a0374c-225d-4f8b-a144-7333f5fb152c" />


6. Vérifions qu'il n'existe plus
   <img width="359" height="741" alt="Capture d&#39;écran 2026-04-26 185436" src="https://github.com/user-attachments/assets/e67082fb-a3df-4b55-a81a-bea2a46fa965" />
