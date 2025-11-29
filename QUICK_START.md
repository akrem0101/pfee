# 🚀 Guide de Démarrage Rapide - Mon-PFE

## ⚡ Démarrage en 5 Minutes

### Étape 1: Démarrer le Backend (2 min)

```bash
# Naviguer vers le dossier backend
cd mon-pfe-backend

# Installer les dépendances (première fois seulement)
npm install

# Créer les données de test (première fois seulement)
node seed.js

# Démarrer le serveur
npm run dev
```

✅ **Vérification**: Vous devriez voir `🚀 Server running on port 3000`

### Étape 2: Lancer l'Application Android (3 min)

1. **Ouvrir Android Studio**
   - Ouvrir le dossier `pfe`

2. **Synchroniser Gradle**
   - Cliquer sur "Sync Now" si demandé
   - Attendre la fin de la synchronisation

3. **Démarrer un émulateur**
   - Cliquer sur l'icône AVD Manager
   - Lancer un émulateur Android

4. **Lancer l'app**
   - Cliquer sur le bouton Run (▶️)
   - Attendre l'installation

✅ **Vérification**: L'application devrait s'ouvrir sur l'écran de connexion

### Étape 3: Se Connecter

Utiliser un compte de test :
- **Email**: `student@example.com`
- **Password**: `password123`

---

## 🎯 Fonctionnalités à Tester

### 1. Page d'Accueil
- ✅ Voir les statistiques en temps réel
- ✅ Explorer les domaines populaires
- ✅ Consulter les offres à la une

### 2. Recherche
- ✅ Rechercher des offres par mot-clé
- ✅ Filtrer par domaine (Informatique, Marketing, etc.)
- ✅ Filtrer par localisation

### 3. Détails d'Offre
- ✅ Voir les détails complets
- ✅ Sauvegarder une offre (⭐)
- ✅ Postuler à une offre

### 4. Mes Candidatures
- ✅ Voir toutes vos candidatures
- ✅ Vérifier le statut (En attente, Acceptée, Rejetée)

### 5. Offres Sauvegardées
- ✅ Accéder à vos favoris
- ✅ Retirer des favoris

---

## 🔧 Configuration Avancée

### Changer l'URL du Backend

**Pour un appareil physique:**

1. Trouver votre adresse IP locale:
   ```bash
   # Windows
   ipconfig
   
   # Mac/Linux
   ifconfig
   ```

2. Modifier `RetrofitClient.java`:
   ```java
   private static final String BASE_URL = "http://VOTRE_IP:3000/api/";
   ```

### Ajouter Firebase

1. Aller sur [Firebase Console](https://console.firebase.google.com/)
2. Créer un projet
3. Ajouter une application Android
4. Télécharger `google-services.json`
5. Placer dans `app/`

---

## 📱 Navigation dans l'App

```
Écran de Connexion
    ↓
Page d'Accueil
    ├─→ Recherche (🔍)
    ├─→ Offres Sauvegardées (⭐)
    └─→ Profil (👤)
        └─→ Mes Candidatures

Détails d'Offre
    ├─→ Postuler
    └─→ Sauvegarder
```

---

## 🐛 Problèmes Courants

### ❌ "Cannot connect to backend"
**Solution**: Vérifier que le backend est démarré et utiliser `10.0.2.2` pour l'émulateur

### ❌ "MongoDB connection error"
**Solution**: Démarrer MongoDB localement ou utiliser MongoDB Atlas

### ❌ "Build failed"
**Solution**: 
1. `File > Invalidate Caches > Invalidate and Restart`
2. `Build > Clean Project`
3. `Build > Rebuild Project`

---

## 📞 Support

Pour toute question, consulter :
- [README.md](README.md) - Documentation complète
- [BACKEND_API.md](BACKEND_API.md) - Documentation API

---

**Bon développement ! 🎉**
