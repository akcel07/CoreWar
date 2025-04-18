==============================
🛠️ GUIDE ANT - Fichier build.xml
==============================

Ce fichier décrit les commandes disponibles dans le build.xml du projet CoreWar.

📁 Fichiers importants :
- src/    → code source Java
- test/   → fichiers de test JUnit
- lib/    → bibliothèques .jar (JUnit, Mockito, etc.)
- build/  → (généré automatiquement)
- build.xml → fichier Ant


──────────────────────────────
📦 1. Compiler tout le projet :
──────────────────────────────
Compile le code source + les tests avec les bibliothèques .jar

Commande :
    ant compile


──────────────────────────────────────
▶️ 2. Lancer l’application console :
──────────────────────────────────────
Exécute la classe :
    model.coeur.Main

Commande :
    ant run-console


──────────────────────────────────────
🖥️ 3. Lancer l’interface graphique :
──────────────────────────────────────
Exécute la classe :
    Demo.java (interface Swing)

Commande :
    ant run-interface


──────────────────────────────────────
🧬 4. Lancer l’algorithme génétique :
──────────────────────────────────────
Exécute la classe :
    model.genetic.MainGenetic

Commande :
    ant run-genetic


──────────────────────────────────────
🧪 5. Lancer tous les tests unitaires :
──────────────────────────────────────
Exécute la classe :
    test.TestRunner

Commande :
    ant run-test




──────────────────────────────────────
🧹 6. Nettoyer les fichiers compilés :
──────────────────────────────────────
Supprime complètement le dossier `build/`

Commande :
    ant clean


==============================
✅ Fin du guide - 
==============================

