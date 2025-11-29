# 🔨 Guide de Build - Mon-PFE

## 📋 Prérequis

Avant de builder le projet, assurez-vous d'avoir :

- ✅ **Android Studio** (Arctic Fox ou plus récent)
- ✅ **JDK 11** ou supérieur
- ✅ **Android SDK** (API 24 minimum, API 36 recommandé)
- ✅ **Gradle** (géré automatiquement par Android Studio)
- ✅ **Node.js** v14+ (pour le backend)
- ✅ **MongoDB** (local ou Atlas)

---

## 🚀 Build du Projet Android

### Méthode 1: Via Android Studio (Recommandé)

#### 1. Ouvrir le Projet
```
File > Open > Sélectionner le dossier 'pfe'
```

#### 2. Synchroniser Gradle
```
File > Sync Project with Gradle Files
```
Ou cliquer sur l'icône "Sync" dans la barre d'outils.

#### 3. Nettoyer le Projet (si nécessaire)
```
Build > Clean Project
```

#### 4. Rebuild le Projet
```
Build > Rebuild Project
```

#### 5. Lancer l'Application
```
Run > Run 'app'
```
Ou cliquer sur le bouton ▶️ (Run)

---

### Méthode 2: Via Ligne de Commande

#### Windows
```bash
cd pfe
gradlew clean
gradlew build
gradlew installDebug
```

#### Mac/Linux
```bash
cd pfe
./gradlew clean
./gradlew build
./gradlew installDebug
```

---

## 🔧 Résolution des Problèmes de Build

### ❌ Erreur: "SDK location not found"

**Solution:**
Créer `local.properties` à la racine du projet :
```properties
sdk.dir=C\:\\Users\\VOTRE_NOM\\AppData\\Local\\Android\\Sdk
```

### ❌ Erreur: "Gradle sync failed"

**Solution:**
1. Invalider les caches :
   ```
   File > Invalidate Caches > Invalidate and Restart
   ```

2. Supprimer les dossiers `.gradle` et `.idea`

3. Re-synchroniser Gradle

### ❌ Erreur: "Manifest merger failed"

**Solution:**
Vérifier que `AndroidManifest.xml` est bien formé (pas de duplication).

### ❌ Erreur: "Cannot resolve symbol"

**Solution:**
1. Synchroniser Gradle
2. Rebuild le projet
3. Vérifier les imports

### ❌ Erreur: "Execution failed for task ':app:processDebugResources'"

**Solution:**
Vérifier que tous les fichiers XML dans `res/` sont valides.

---

## 📦 Générer un APK

### APK Debug (pour tests)

#### Via Android Studio:
```
Build > Build Bundle(s) / APK(s) > Build APK(s)
```

L'APK sera dans : `app/build/outputs/apk/debug/app-debug.apk`

#### Via Ligne de Commande:
```bash
gradlew assembleDebug
```

### APK Release (pour production)

#### 1. Créer un Keystore
```bash
keytool -genkey -v -keystore mon-pfe-release.keystore -alias mon-pfe -keyalg RSA -keysize 2048 -validity 10000
```

#### 2. Configurer dans `app/build.gradle.kts`
```kotlin
android {
    signingConfigs {
        create("release") {
            storeFile = file("../mon-pfe-release.keystore")
            storePassword = "VOTRE_MOT_DE_PASSE"
            keyAlias = "mon-pfe"
            keyPassword = "VOTRE_MOT_DE_PASSE"
        }
    }
    
    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("release")
            isMinifyEnabled = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
}
```

#### 3. Builder l'APK Release
```bash
gradlew assembleRelease
```

L'APK sera dans : `app/build/outputs/apk/release/app-release.apk`

---

## 🧪 Exécuter les Tests

### Tests Unitaires
```bash
gradlew test
```

### Tests d'Instrumentation
```bash
gradlew connectedAndroidTest
```

---

## 🔍 Vérifier la Configuration

### Vérifier les Dépendances
```bash
gradlew dependencies
```

### Vérifier les Tâches Disponibles
```bash
gradlew tasks
```

### Vérifier la Version de Gradle
```bash
gradlew --version
```

---

## 📱 Configuration des Émulateurs

### Créer un Émulateur Android

1. Ouvrir AVD Manager :
   ```
   Tools > Device Manager
   ```

2. Créer un nouveau device :
   - Cliquer sur "Create Virtual Device"
   - Choisir un appareil (ex: Pixel 5)
   - Choisir une image système (API 30+)
   - Configurer et terminer

3. Lancer l'émulateur

---

## 🌐 Configuration du Backend

### 1. Installer les Dépendances
```bash
cd mon-pfe-backend
npm install
```

### 2. Configurer MongoDB

**Option A: MongoDB Local**
```bash
# Démarrer MongoDB
mongod
```

**Option B: MongoDB Atlas**
Créer un fichier `.env` :
```env
MONGODB_URI=mongodb+srv://username:password@cluster.mongodb.net/mon-pfe
```

### 3. Initialiser les Données
```bash
node seed.js
```

### 4. Démarrer le Serveur
```bash
npm run dev
```

---

## 🔄 Workflow de Développement

### 1. Développement
```bash
# Backend
cd mon-pfe-backend
npm run dev

# Android (dans un autre terminal)
cd pfe
gradlew installDebug
```

### 2. Tests
```bash
# Backend
npm test

# Android
gradlew test
gradlew connectedAndroidTest
```

### 3. Build Production
```bash
# Backend
npm start

# Android
gradlew assembleRelease
```

---

## 📊 Vérification de la Santé du Projet

### Checklist Avant Build

- [ ] Toutes les dépendances sont installées
- [ ] Gradle est synchronisé
- [ ] Pas d'erreurs de compilation
- [ ] `google-services.json` est présent
- [ ] Le backend est accessible
- [ ] MongoDB est en cours d'exécution
- [ ] Les variables d'environnement sont configurées

### Commandes de Diagnostic

```bash
# Vérifier la configuration Android
gradlew properties

# Nettoyer complètement
gradlew clean

# Vérifier les erreurs Lint
gradlew lint

# Générer un rapport de build
gradlew build --scan
```

---

## 🎯 Optimisation du Build

### Activer le Build Cache
Dans `gradle.properties` :
```properties
org.gradle.caching=true
org.gradle.parallel=true
org.gradle.configureondemand=true
```

### Augmenter la Mémoire Gradle
Dans `gradle.properties` :
```properties
org.gradle.jvmargs=-Xmx4096m -XX:MaxPermSize=512m
```

---

## 📝 Logs et Debugging

### Voir les Logs Gradle
```bash
gradlew build --info
gradlew build --debug
```

### Voir les Logs Android
```bash
adb logcat
```

### Filtrer les Logs par Tag
```bash
adb logcat -s "MonPFE"
```

---

## 🚀 Déploiement

### Google Play Store

1. **Générer un APK/AAB signé**
2. **Créer un compte développeur** Google Play
3. **Créer une nouvelle application**
4. **Uploader l'APK/AAB**
5. **Remplir les informations** (description, screenshots, etc.)
6. **Soumettre pour review**

### Distribution Interne

1. Partager l'APK directement
2. Utiliser Firebase App Distribution
3. Utiliser un service de distribution interne

---

## 📞 Support

En cas de problème :

1. Vérifier la [documentation Android](https://developer.android.com/)
2. Consulter [Stack Overflow](https://stackoverflow.com/)
3. Vérifier les logs Gradle et Android
4. Nettoyer et rebuild le projet

---

**Bon build ! 🎉**
