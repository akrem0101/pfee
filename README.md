# Mon-PFE - Application de Gestion de Stages

## 📱 Description

**Mon-PFE** est une application Android complète permettant aux étudiants de rechercher, postuler et gérer leurs stages de fin d'études (PFE). L'application offre une interface moderne et intuitive pour connecter les étudiants avec les entreprises.

## ✨ Fonctionnalités

### 🔐 Authentification
- Inscription et connexion sécurisées
- Authentification Firebase + Backend JWT
- Gestion de session utilisateur

### 🏠 Page d'Accueil
- Statistiques en temps réel (offres actives, entreprises, étudiants)
- Domaines populaires (Informatique, Marketing, Finance, Génie)
- Offres à la une
- Navigation intuitive

### 🔍 Recherche d'Offres
- Recherche par mots-clés
- Filtres par domaine et localisation
- Liste d'offres dynamique
- Détails complets des offres

### 📋 Détails d'Offre
- Informations complètes (titre, entreprise, localisation, durée)
- Description et exigences
- Compétences requises (affichées en chips)
- Bouton "Postuler" pour candidater
- Bouton "Sauvegarder" pour ajouter aux favoris

### ⭐ Offres Sauvegardées
- Liste des offres favorites
- Accès rapide aux offres sauvegardées
- Gestion des favoris

### 📝 Mes Candidatures
- Suivi de toutes les candidatures
- Statut des candidatures (En attente, Acceptée, Rejetée)
- Historique complet

### 👤 Profil Utilisateur
- Informations personnelles
- Accès rapide à "Mes candidatures"
- Déconnexion

## 🏗️ Architecture

### Frontend (Android)
```
app/
├── src/main/java/com/example/pfe/
│   ├── MainActivity.java              # Écran de démarrage
│   ├── login.java                     # Connexion
│   ├── RegisterActivity.java          # Inscription
│   ├── HomeActivity.java              # Page d'accueil
│   ├── SearchActivity.java            # Recherche d'offres
│   ├── JobDetailsActivity.java        # Détails d'une offre
│   ├── SavedJobsActivity.java         # Offres sauvegardées
│   ├── MyApplicationsActivity.java    # Mes candidatures
│   ├── ProfileActivity.java           # Profil utilisateur
│   ├── adapters/
│   │   ├── JobAdapter.java            # Adapter pour les offres
│   │   └── ApplicationAdapter.java    # Adapter pour les candidatures
│   ├── api/
│   │   ├── ApiClient.java             # Client Retrofit
│   │   ├── ApiService.java            # Interface API
│   │   └── RetrofitClient.java        # Configuration Retrofit
│   ├── models/
│   │   ├── User.java                  # Modèle utilisateur
│   │   ├── Job.java                   # Modèle offre
│   │   ├── Application.java           # Modèle candidature
│   │   ├── Company.java               # Modèle entreprise
│   │   └── ...
│   ├── repository/
│   │   ├── AuthRepository.java        # Gestion authentification
│   │   ├── JobRepository.java         # Gestion offres
│   │   ├── ApplicationRepository.java # Gestion candidatures
│   │   └── SavedJobRepository.java    # Gestion favoris
│   └── utils/
│       └── SharedPreferencesManager.java
└── res/
    ├── layout/                        # Layouts XML
    ├── drawable/                      # Icônes et drawables
    └── values/                        # Couleurs, strings, etc.
```

### Backend (Node.js + Express + MongoDB)
```
mon-pfe-backend/
├── server.js                          # Point d'entrée
├── models/
│   ├── User.js                        # Schéma utilisateur
│   ├── Job.js                         # Schéma offre
│   ├── Application.js                 # Schéma candidature
│   └── SavedJob.js                    # Schéma favoris
├── routes/
│   ├── auth.js                        # Routes authentification
│   ├── jobs.js                        # Routes offres
│   ├── applications.js                # Routes candidatures
│   ├── stats.js                       # Routes statistiques
│   └── savedJobs.js                   # Routes favoris
├── middleware/
│   └── auth.js                        # Middleware JWT
└── seed.js                            # Données de test
```

## 🚀 Installation et Configuration

### Prérequis
- Android Studio (dernière version)
- Node.js (v14+)
- MongoDB (local ou Atlas)
- JDK 11+

### Configuration du Backend

1. **Installer les dépendances**
```bash
cd mon-pfe-backend
npm install
```

2. **Créer le fichier `.env`**
```env
PORT=3000
MONGODB_URI=mongodb://localhost:27017/mon-pfe
JWT_SECRET=votre_secret_jwt_ici
```

3. **Initialiser la base de données avec des données de test**
```bash
node seed.js
```

4. **Démarrer le serveur**
```bash
npm run dev
```

Le backend sera accessible sur `http://localhost:3000`

### Configuration de l'Application Android

1. **Ouvrir le projet dans Android Studio**
```bash
cd pfe
# Ouvrir avec Android Studio
```

2. **Synchroniser Gradle**
- Cliquer sur "Sync Now" quand Android Studio le demande

3. **Configurer l'URL du backend**
- Pour l'émulateur Android : `http://10.0.2.2:3000/api/`
- Pour un appareil physique : `http://VOTRE_IP:3000/api/`

Modifier dans `RetrofitClient.java` :
```java
private static final String BASE_URL = "http://10.0.2.2:3000/api/";
```

4. **Ajouter le fichier `google-services.json`**
- Télécharger depuis Firebase Console
- Placer dans `app/`

5. **Lancer l'application**
- Connecter un appareil ou démarrer un émulateur
- Cliquer sur "Run" (▶️)

## 📡 API Endpoints

### Authentification
- `POST /api/auth/login` - Connexion
- `POST /api/auth/register` - Inscription
- `GET /api/auth/me` - Utilisateur actuel

### Offres
- `GET /api/jobs` - Liste des offres (avec filtres)
- `GET /api/jobs/featured` - Offres à la une
- `GET /api/jobs/:id` - Détails d'une offre
- `POST /api/jobs` - Créer une offre (entreprise)

### Candidatures
- `GET /api/applications` - Liste des candidatures
- `POST /api/applications` - Créer une candidature
- `GET /api/applications/:id` - Détails d'une candidature

### Statistiques
- `GET /api/stats/overview` - Statistiques générales
- `GET /api/stats/domains` - Statistiques par domaine

### Favoris
- `GET /api/users/:userId/saved` - Offres sauvegardées
- `POST /api/users/:userId/saved/:jobId` - Sauvegarder une offre
- `DELETE /api/users/:userId/saved/:jobId` - Retirer une offre

## 🎨 Design

### Couleurs Principales
- **Primary Blue**: `#5E72E4`
- **Card Background**: `#F8F9FA`
- **Text Primary**: `#2D3748`
- **Text Secondary**: `#718096`

### Domaines
- **Informatique**: `#4299E1` (Bleu)
- **Marketing**: `#ED64A6` (Rose)
- **Finance**: `#48BB78` (Vert)
- **Génie**: `#9F7AEA` (Violet)

## 🔧 Technologies Utilisées

### Frontend
- **Android SDK** (API 24+)
- **Java** (JDK 11)
- **Material Design Components**
- **Retrofit** (Networking)
- **Gson** (JSON parsing)
- **Firebase Authentication**
- **RecyclerView** (Listes)

### Backend
- **Node.js** + **Express.js**
- **MongoDB** + **Mongoose**
- **JWT** (JSON Web Tokens)
- **bcryptjs** (Hashing passwords)
- **CORS**

## 📝 Comptes de Test

Après avoir exécuté `seed.js`, vous pouvez utiliser :

**Étudiant:**
- Email: `student@example.com`
- Password: `password123`

**Entreprise:**
- Email: `company@example.com`
- Password: `password123`

## 🐛 Dépannage

### Le backend ne démarre pas
- Vérifier que MongoDB est en cours d'exécution
- Vérifier le fichier `.env`
- Installer les dépendances : `npm install`

### L'application ne se connecte pas au backend
- Vérifier l'URL dans `RetrofitClient.java`
- Pour l'émulateur, utiliser `10.0.2.2` au lieu de `localhost`
- Vérifier que le backend est en cours d'exécution

### Erreurs de build Gradle
- Synchroniser Gradle : `File > Sync Project with Gradle Files`
- Nettoyer le projet : `Build > Clean Project`
- Rebuild : `Build > Rebuild Project`

## 📚 Documentation Supplémentaire

- [BACKEND_API.md](BACKEND_API.md) - Documentation complète de l'API
- [IMPLEMENTATION_SUMMARY.md](IMPLEMENTATION_SUMMARY.md) - Résumé de l'implémentation

## 👥 Contribution

Ce projet a été développé dans le cadre d'un projet de fin d'études (PFE).

## 📄 Licence

Ce projet est à usage éducatif.

---

**Développé avec ❤️ pour faciliter la recherche de stages**
