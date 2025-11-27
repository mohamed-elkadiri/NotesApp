# NotesApp

Application Android simple avec Navigation Component pour gérer une liste de notes.

## Prérequis

- Android Studio Hedgehog (2023.1.1) ou version ultérieure
- JDK 8 ou supérieur
- Android SDK (API 24 minimum)
- Gradle 8.0 ou supérieur

## Structure du projet

- **MainActivity** : Activité principale avec NavHostFragment
- **NotesListFragment** : Liste de notes avec RecyclerView
- **NoteDetailFragment** : Détail d'une note
- **SettingsFragment** : Paramètres avec switch thème

## Installation et exécution

### Option 1 : Via Android Studio (Recommandé)

1. **Ouvrir le projet**
   - Lancez Android Studio
   - Sélectionnez `File` → `Open`
   - Naviguez vers le dossier `D:\appNote` et sélectionnez-le
   - Cliquez sur `OK`

2. **Synchroniser Gradle**
   - Android Studio devrait automatiquement détecter et synchroniser les fichiers Gradle
   - Si ce n'est pas le cas, cliquez sur `File` → `Sync Project with Gradle Files`

3. **Configurer un émulateur ou un appareil**
   - **Émulateur** : `Tools` → `Device Manager` → `Create Device` (choisissez un appareil virtuel)
   - **Appareil physique** : Activez le mode développeur et le débogage USB sur votre appareil Android

4. **Exécuter l'application**
   - Cliquez sur le bouton `Run` (▶️) dans la barre d'outils
   - Ou utilisez le raccourci `Shift + F10` (Windows/Linux) ou `Ctrl + R` (Mac)
   - Sélectionnez l'appareil/émulateur cible
   - L'application devrait se compiler et s'installer automatiquement

### Option 2 : Via ligne de commande

1. **Ouvrir un terminal** dans le dossier du projet (`D:\appNote`)

2. **Vérifier que Gradle est installé**
   ```bash
   gradle --version
   ```

3. **Compiler le projet**
   ```bash
   ./gradlew build
   ```
   (Windows : `gradlew.bat build`)

4. **Installer sur un appareil connecté**
   ```bash
   ./gradlew installDebug
   ```
   (Windows : `gradlew.bat installDebug`)

5. **Exécuter les tests** (optionnel)
   ```bash
   ./gradlew test
   ```

## Utilisation de l'application

1. **Liste des notes** : L'écran principal affiche une liste de 20 notes factices
2. **Voir le détail** : Cliquez sur une note pour voir son contenu détaillé
3. **Paramètres** : Cliquez sur le menu "Settings" dans la barre d'outils pour accéder aux paramètres
4. **Thème** : Utilisez le switch dans les paramètres pour simuler le changement de thème

## Navigation

- **NotesListFragment** → **NoteDetailFragment** : Clic sur une note
- **Toolbar** → **SettingsFragment** : Menu "Settings"

## Technologies utilisées

- Kotlin
- Android Navigation Component
- View Binding
- Material Design Components
- RecyclerView

## Structure des fichiers

```
appNote/
├── app/
│   ├── build.gradle
│   ├── src/
│   │   └── main/
│   │       ├── AndroidManifest.xml
│   │       ├── java/com/example/notesapp/
│   │       │   ├── MainActivity.kt
│   │       │   ├── NotesListFragment.kt
│   │       │   ├── NoteDetailFragment.kt
│   │       │   ├── SettingsFragment.kt
│   │       │   ├── Note.kt
│   │       │   └── NotesAdapter.kt
│   │       └── res/
│   │           ├── layout/
│   │           ├── menu/
│   │           ├── navigation/
│   │           └── values/
│   ├── proguard-rules.pro
│   └── ...
├── build.gradle
├── settings.gradle
├── gradle.properties
└── README.md
```

## Dépannage

### Erreur de synchronisation Gradle
- Vérifiez votre connexion Internet (téléchargement des dépendances)
- Invalidez les caches : `File` → `Invalidate Caches / Restart`

### Erreur de compilation
- Vérifiez que le SDK Android est correctement installé
- Assurez-vous que toutes les dépendances sont à jour

### L'application ne s'installe pas
- Vérifiez que le débogage USB est activé sur votre appareil
- Vérifiez que l'émulateur est démarré et prêt

## Notes

- Les notes sont générées de manière factice (20 notes d'exemple)
- Le switch de thème dans les paramètres est simulé (ne change pas réellement le thème système)

