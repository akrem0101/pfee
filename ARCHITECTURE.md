# 🏗️ Architecture Mon-PFE

## Vue d'Ensemble du Système

```
┌─────────────────────────────────────────────────────────────────┐
│                        UTILISATEUR                              │
│                     (Étudiant / Entreprise)                     │
└────────────────────────┬────────────────────────────────────────┘
                         │
                         ▼
┌─────────────────────────────────────────────────────────────────┐
│                   APPLICATION ANDROID                           │
│                                                                 │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐         │
│  │   Activities │  │   Adapters   │  │    Models    │         │
│  │              │  │              │  │              │         │
│  │ • Home       │  │ • JobAdapter │  │ • User       │         │
│  │ • Search     │  │ • AppAdapter │  │ • Job        │         │
│  │ • Details    │  │              │  │ • Application│         │
│  │ • Saved      │  │              │  │ • Company    │         │
│  │ • MyApps     │  │              │  │              │         │
│  │ • Profile    │  │              │  │              │         │
│  └──────┬───────┘  └──────────────┘  └──────────────┘         │
│         │                                                       │
│         ▼                                                       │
│  ┌──────────────────────────────────────────────────┐          │
│  │              REPOSITORIES                        │          │
│  │                                                  │          │
│  │  • JobRepository                                 │          │
│  │  • ApplicationRepository                         │          │
│  │  • SavedJobRepository                            │          │
│  │  • AuthRepository                                │          │
│  └──────────────────────┬───────────────────────────┘          │
│                         │                                       │
│                         ▼                                       │
│  ┌──────────────────────────────────────────────────┐          │
│  │              API CLIENT (Retrofit)               │          │
│  │                                                  │          │
│  │  • HTTP Interceptors                             │          │
│  │  • JWT Authentication                            │          │
│  │  • Error Handling                                │          │
│  │  • Logging                                       │          │
│  └──────────────────────┬───────────────────────────┘          │
└─────────────────────────┼────────────────────────────────────────┘
                          │
                          │ HTTP/HTTPS
                          │ REST API
                          │
                          ▼
┌─────────────────────────────────────────────────────────────────┐
│                    BACKEND API (Node.js)                        │
│                                                                 │
│  ┌──────────────────────────────────────────────────┐          │
│  │                   ROUTES                         │          │
│  │                                                  │          │
│  │  • /api/auth      (Authentication)               │          │
│  │  • /api/jobs      (Job Management)               │          │
│  │  • /api/applications (Applications)              │          │
│  │  • /api/stats     (Statistics)                   │          │
│  │  • /api/users/:id/saved (Saved Jobs)             │          │
│  └──────────────────────┬───────────────────────────┘          │
│                         │                                       │
│                         ▼                                       │
│  ┌──────────────────────────────────────────────────┐          │
│  │              MIDDLEWARE                          │          │
│  │                                                  │          │
│  │  • JWT Verification                              │          │
│  │  • CORS                                          │          │
│  │  • Body Parser                                   │          │
│  │  • Error Handler                                 │          │
│  └──────────────────────┬───────────────────────────┘          │
│                         │                                       │
│                         ▼                                       │
│  ┌──────────────────────────────────────────────────┐          │
│  │              CONTROLLERS                         │          │
│  │                                                  │          │
│  │  • authController                                │          │
│  │  • jobController                                 │          │
│  │  • applicationController                         │          │
│  │  • statsController                               │          │
│  └──────────────────────┬───────────────────────────┘          │
│                         │                                       │
│                         ▼                                       │
│  ┌──────────────────────────────────────────────────┐          │
│  │              MODELS (Mongoose)                   │          │
│  │                                                  │          │
│  │  • User Schema                                   │          │
│  │  • Job Schema                                    │          │
│  │  • Application Schema                            │          │
│  │  • SavedJob Schema                               │          │
│  └──────────────────────┬───────────────────────────┘          │
└─────────────────────────┼────────────────────────────────────────┘
                          │
                          ▼
┌─────────────────────────────────────────────────────────────────┐
│                    BASE DE DONNÉES                              │
│                      MongoDB                                    │
│                                                                 │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐         │
│  │ users        │  │ jobs         │  │ applications │         │
│  │              │  │              │  │              │         │
│  │ • _id        │  │ • _id        │  │ • _id        │         │
│  │ • email      │  │ • title      │  │ • studentId  │         │
│  │ • password   │  │ • description│  │ • jobId      │         │
│  │ • firstName  │  │ • companyId  │  │ • status     │         │
│  │ • lastName   │  │ • domain     │  │ • appliedAt  │         │
│  │ • role       │  │ • location   │  │              │         │
│  │ • ...        │  │ • ...        │  │              │         │
│  └──────────────┘  └──────────────┘  └──────────────┘         │
│                                                                 │
│  ┌──────────────┐                                              │
│  │ savedJobs    │                                              │
│  │              │                                              │
│  │ • _id        │                                              │
│  │ • userId     │                                              │
│  │ • jobId      │                                              │
│  │ • savedAt    │                                              │
│  └──────────────┘                                              │
└─────────────────────────────────────────────────────────────────┘


┌─────────────────────────────────────────────────────────────────┐
│                    SERVICES EXTERNES                            │
│                                                                 │
│  ┌──────────────────────┐                                      │
│  │  Firebase Auth       │                                      │
│  │                      │                                      │
│  │  • Authentication    │                                      │
│  │  • User Management   │                                      │
│  └──────────────────────┘                                      │
└─────────────────────────────────────────────────────────────────┘
```

---

## Flux de Données Détaillé

### 1️⃣ Authentification

```
User Input (Login)
    ↓
LoginActivity
    ↓
AuthRepository
    ↓
ApiService.login()
    ↓
Backend /api/auth/login
    ↓
Verify credentials
    ↓
Generate JWT Token
    ↓
Return User + Token
    ↓
Store in SharedPreferences
    ↓
Navigate to HomeActivity
```

### 2️⃣ Affichage des Offres

```
HomeActivity.onCreate()
    ↓
JobRepository.getFeaturedJobs()
    ↓
ApiService.getFeaturedJobs()
    ↓
Backend /api/jobs/featured
    ↓
MongoDB Query (status: "active", limit: 10)
    ↓
Return List<Job>
    ↓
JobAdapter.updateJobs()
    ↓
RecyclerView Display
```

### 3️⃣ Postuler à une Offre

```
User clicks "Postuler"
    ↓
JobDetailsActivity
    ↓
Create Application object
    ↓
ApplicationRepository.createApplication()
    ↓
ApiService.createApplication()
    ↓
Backend /api/applications (POST)
    ↓
Verify JWT Token
    ↓
Save to MongoDB
    ↓
Return Application
    ↓
Show Success Message
    ↓
Update UI
```

### 4️⃣ Sauvegarder une Offre

```
User clicks "Save" icon
    ↓
JobDetailsActivity.toggleSaveJob()
    ↓
SavedJobRepository.saveJob()
    ↓
ApiService.saveJob()
    ↓
Backend /api/users/:userId/saved/:jobId (POST)
    ↓
Create SavedJob document
    ↓
Save to MongoDB
    ↓
Return Success
    ↓
Update UI (filled bookmark icon)
```

---

## Architecture en Couches

```
┌─────────────────────────────────────┐
│      PRESENTATION LAYER             │
│  (Activities, Fragments, Adapters)  │
└──────────────┬──────────────────────┘
               │
               ▼
┌─────────────────────────────────────┐
│      BUSINESS LOGIC LAYER           │
│      (Repositories, ViewModels)     │
└──────────────┬──────────────────────┘
               │
               ▼
┌─────────────────────────────────────┐
│      DATA LAYER                     │
│  (API Client, Local Storage)        │
└──────────────┬──────────────────────┘
               │
               ▼
┌─────────────────────────────────────┐
│      NETWORK LAYER                  │
│      (Retrofit, OkHttp)             │
└──────────────┬──────────────────────┘
               │
               ▼
┌─────────────────────────────────────┐
│      BACKEND API                    │
│   (Express.js, MongoDB)             │
└─────────────────────────────────────┘
```

---

## Patterns de Conception Utilisés

### 1. **Repository Pattern**
```
Activity → Repository → API Service → Backend
```
- Abstraction de la source de données
- Facilite les tests
- Centralise la logique métier

### 2. **Adapter Pattern**
```
RecyclerView → Adapter → ViewHolder → Item Layout
```
- Affichage de listes
- Réutilisabilité
- Performance optimisée

### 3. **Singleton Pattern**
```
RetrofitClient.getInstance()
SharedPreferencesManager.getInstance()
```
- Instance unique
- Économie de ressources
- Accès global

### 4. **Observer Pattern**
```
Repository → Callback → Activity → UI Update
```
- Communication asynchrone
- Découplage
- Gestion d'événements

---

## Sécurité

```
┌─────────────────────────────────────┐
│         CLIENT (Android)            │
│                                     │
│  1. User Login                      │
│  2. Receive JWT Token               │
│  3. Store Token (SharedPreferences) │
│  4. Include Token in Headers        │
└──────────────┬──────────────────────┘
               │
               │ Authorization: Bearer <token>
               │
               ▼
┌─────────────────────────────────────┐
│         BACKEND API                 │
│                                     │
│  1. Verify JWT Token                │
│  2. Extract User ID                 │
│  3. Check Permissions               │
│  4. Process Request                 │
│  5. Return Response                 │
└─────────────────────────────────────┘
```

---

## Gestion des Erreurs

```
API Call
    ↓
Try
    ↓
Success? ──Yes──→ onSuccess(data)
    │                    ↓
    No                Update UI
    ↓
Catch Error
    ↓
Network Error? ──Yes──→ "Erreur de connexion"
    │
    No
    ↓
Server Error? ──Yes──→ "Erreur serveur"
    │
    No
    ↓
Other Error ──→ Display Error Message
    ↓
onError(message)
    ↓
Show Toast/Snackbar
```

---

## Performance et Optimisation

### Caching Strategy
```
Request Data
    ↓
Check Local Cache
    ↓
Cache Hit? ──Yes──→ Return Cached Data
    │                       ↓
    No                  Update UI
    ↓
Fetch from API
    ↓
Store in Cache
    ↓
Return Fresh Data
```

### Pagination
```
User Scrolls to Bottom
    ↓
Load More Trigger
    ↓
Fetch Next Page (page + 1)
    ↓
Append to Existing List
    ↓
Notify Adapter
    ↓
Update RecyclerView
```

---

**Architecture conçue pour la scalabilité, la maintenabilité et la performance** 🚀
