# 📝 Application Todo Simple

## Description
Une application Android de gestion de tâches (Todo List) créée avec Kotlin. Parfaite pour apprendre les bases du développement Android.

##  Concepts Abordés

### 1. **SQLite Database**
- Création d'une base de données locale
- Opérations CRUD (Create, Read, Update, Delete)
- Classe `DatabaseHelper` qui étend `SQLiteOpenHelper`

### 2. **RecyclerView**
- Affichage de listes dynamiques
- Utilisation d'un `Adapter` personnalisé
- Pattern `ViewHolder` pour la performance

### 3. **Intents**
- Navigation entre 3 activités différentes
- Passage de données entre activités avec `putExtra()`
- Retour automatique à l'activité précédente

### 4. **Layout XML**
- **RelativeLayout** : positionnement relatif des éléments
- Utilisation de composants de base (Button, EditText, CheckBox, TextView)

##  Structure de l'Application

### Activités
1. **MainActivity** : Liste de toutes les tâches
2. **AddTodoActivity** : Ajouter une nouvelle tâche
3. **ViewTodoActivity** : Voir détails / Supprimer une tâche

### Classes Principales
- `Todo.kt` : Modèle de données (data class)
- `DatabaseHelper.kt` : Gestion de la base SQLite
- `TodoAdapter.kt` : Adapter pour le RecyclerView

## Fonctionnalités

- Ajouter des tâches avec titre et description
-  Marquer les tâches comme complétées
-  Voir les détails d'une tâche
-  Supprimer des tâches
-  Persistance des données (SQLite)
-  Messages Toast pour les confirmations


