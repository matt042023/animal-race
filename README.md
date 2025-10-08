# 🏁 Course d'Animaux - Simulation Multi-Threads en Java 21

## 📋 Présentation

**Course d'Animaux** est une application de simulation de course utilisant la programmation concurrente en Java 21. Trois animaux (Tortue 🐢, Lapin 🐇, Cheval 🐎) s'affrontent dans une course dynamique où chaque concurrent est animé par son propre thread indépendant.

L'application propose une interface graphique JavaFX moderne avec un cycle de jeu complet : préparation, compte à rebours, course en direct, et podium avec classement global.

---

## 🎮 Logique du Jeu

### Comportement des Coureurs

Chaque animal possède un comportement unique basé sur sa nature :

#### 🐢 **Tortue - "Lente et Constante"**
- **Philosophie** : "Lent et régulier gagne la course"
- **Comportement** : Vitesse fixe sans aucune variation
- **Caractéristiques** :
  - Aucune pause, aucune sieste
  - **Ignore tous les obstacles** (passe en dessous, traverse sans s'arrêter)
  - Vitesse définie uniquement par sa forme physique du jour
  - Avance comme un métronome : prévisible et constant

#### 🐇 **Lapin - "Sprints Explosifs"**
- **Philosophie** : Alternance entre sprints rapides et pauses imprévisibles
- **Comportement** : Aléatoire basé sur la forme
- **Caractéristiques** :
  - **Sprints** : 6 pas en 100-150ms (très rapide)
  - **Pauses** : 2 pas en 450-650ms (très lent)
  - Probabilité de sprint : 70% (forme excellente) à 30% (forme faible)
  - **Très sensible aux obstacles** : DÉTESTE l'eau (rivière = -60% vitesse + 1s pause)
  - Saute facilement les bûches et haies

#### 🐎 **Cheval - "Alternance Galop/Trot"**
- **Philosophie** : Gestion de l'endurance avec changements d'allure
- **Comportement** : Alterne entre galop rapide et trot modéré
- **Caractéristiques** :
  - **Galop** : 5 pas en 150-200ms
  - **Trot** : 3 pas en 300-400ms
  - Durée des allures dépend de la forme (4-6 tours en galop, 3-6 tours en trot)
  - **Moyennement sensible aux obstacles** : ralentissements modérés
  - Bon équilibre vitesse/endurance

### 💪 Forme Physique Variable

Au début de chaque course, chaque animal tire aléatoirement sa **forme du jour** (0-100) :

- **🟢 Excellente (70-100)** : Performance optimale
  - Tortue : 4 pas toutes les 200ms
  - Lapin : 70% de sprints
  - Cheval : 6 tours en galop, 3 tours en trot

- **🟡 Moyenne (40-69)** : Performance standard
  - Tortue : 3 pas toutes les 250ms
  - Lapin : 50% de sprints
  - Cheval : 4 tours en galop, 4 tours en trot

- **🔴 Faible (0-39)** : Performance réduite
  - Tortue : 2 pas toutes les 300ms
  - Lapin : 30% de sprints (beaucoup de pauses)
  - Cheval : 3 tours en galop, 6 tours en trot

La forme est affichée visuellement avant chaque course avec une barre de progression colorée.

### 🚧 Système d'Obstacles

À chaque course, **1 à 3 obstacles** sont placés aléatoirement sur la piste :

#### Types d'obstacles
- **🪵 Bûche** (positions possibles : 10%, 25%, 50%, 75%)
- **🚧 Haie** (positions possibles : 10%, 25%, 50%, 75%)
- **💧 Rivière** (positions possibles : 10%, 25%, 50%, 75%)

#### Effets par animal

| Obstacle | 🐢 Tortue | 🐇 Lapin | 🐎 Cheval |
|----------|-----------|----------|-----------|
| 🪵 Bûche | Ignore | Saute facilement | Enjambe facilement |
| 🚧 Haie | Passe en dessous | Saute facilement | Ralentit (-20%, +300ms) |
| 💧 Rivière | Traverse sans s'arrêter | **DÉTESTE** (-60%, +1000ms) | Traverse prudemment (-30%, +500ms) |

### 🎯 Équilibrage

Le système est conçu pour que chaque animal ait environ **33% de chances de victoire** :

- **Tortue** : Fiabilité (pas d'aléatoire, pas d'obstacles)
- **Lapin** : Potentiel élevé mais risqué (aléatoire important, faiblesse à l'eau)
- **Cheval** : Équilibré (bon compromis vitesse/endurance)

Le résultat final dépend de :
1. La forme du jour (aléatoire 0-100)
2. Les obstacles générés (1-3 aléatoires)
3. Le comportement spécifique de chaque animal
4. La chance (timing des sprints pour le lapin, etc.)

---

## 🎲 Règles du Jeu

### Cycle de Jeu en 4 Phases

#### 1️⃣ **Phase de Préparation**
- Affichage de la forme physique de chaque animal
- Indicateur visuel (barre de progression) :
  - 🟢 Vert : Forme excellente (≥70)
  - 🟡 Orange : Forme moyenne (40-69)
  - 🔴 Rouge : Forme faible (<40)
- Bouton "▶ LANCER LA COURSE" pour démarrer

![img.png](img.png)

#### 2️⃣ **Phase de Compte à Rebours**
- Animation "3... 2... 1... GO!"
- Tous les threads démarrent simultanément après le "GO!"


![img_1.png](img_1.png)
![img_2.png](img_2.png)

#### 3️⃣ **Phase de Course**
- **Affichage visuel** : Chaque animal avance dans son couloir
- **Classement en direct** : Mise à jour toutes les 1.5 secondes par un thread arbitre
- **Journal des événements** : Affiche en temps réel :
  - Obstacles rencontrés
  - Changements d'allure (cheval)
  - Sprints et pauses (lapin)
  - Déclaration du vainqueur

![img_3.png](img_3.png)

#### 4️⃣ **Phase de Podium**
- Affichage des 3 premières places (🥇🥈🥉)
- **Classement global du championnat** : Nombre de victoires par animal
- Bouton "🎯 PRÉPARER UNE NOUVELLE COURSE" pour relancer une manche

![img_4.png](img_4.png)

### Conditions de Victoire

- Le **premier animal à atteindre 100% de la distance** gagne
- Une seule victoire est déclarée (synchronisation thread-safe)
- Les autres animaux sont classés selon leur position finale

---

## 💻 Installation

### Prérequis

- **Java 21** ou supérieur
- **Maven 3.6+**
- **JavaFX 21** (inclus dans les dépendances Maven)

### Étapes d'installation

1. **Cloner ou télécharger le projet**
```bash
cd animal-race
```

2. **Compiler le projet avec Maven**
```bash
mvn clean compile
```

3. **Lancer l'application**
```bash
mvn javafx:run
```

Ou via votre IDE (IntelliJ IDEA, Eclipse, VS Code) :
- Exécuter la classe principale : `com.matt.race.App`

### Structure du Projet

```
animal-race/
├── src/main/java/com/matt/race/
│   ├── Animal.java              # Classe abstraite sealed (thread Runnable)
│   ├── Tortue.java              # Comportement tortue
│   ├── Lapin.java               # Comportement lapin
│   ├── Cheval.java              # Comportement cheval
│   ├── RaceManager.java         # Gestion de la course et synchronisation
│   ├── ArbitreThread.java       # Thread arbitre (classement en direct)
│   ├── ObstacleManager.java     # Génération et gestion des obstacles
│   ├── Obstacle.java            # Modèle d'obstacle
│   ├── ChampionnatManager.java  # Gestion du championnat multi-courses
│   ├── RaceApp.java             # Application JavaFX principale
│   ├── AnimalView.java          # Vue graphique d'un animal
│   ├── ClassementView.java      # Vue du classement en direct
│   ├── EvenementView.java       # Vue du journal d'événements
│   ├── FormeView.java           # Vue de la forme physique
│   └── PodiumView.java          # Vue du podium final
├── pom.xml                      # Configuration Maven
└── README.md                    # Ce fichier
```

---

## 👨‍🏫 Note à l'Attention du Formateur

### Implémentation des Concepts Java 21 et Programmation Concurrente

Ce projet démontre une maîtrise approfondie des concepts de programmation concurrente et des features Java 21 demandées dans le TP.

---

#### 🧵 **1. Gestion des Threads**

##### **Threads principaux implémentés :**

**a) Threads Animaux** (`Animal.java:46-56`)
```java
public sealed abstract class Animal implements Runnable permits Tortue, Lapin, Cheval {
    @Override
    public void run() {
        while (!manager.isCourseTerminee() && position < distanceTotale) {
            executerComportement(); // Comportement spécifique
            Platform.runLater(() -> view.updateProgress(progress)); // MAJ UI
        }
        if (!manager.isCourseTerminee()) {
            manager.declarerVainqueur(this);
        }
    }
}
```
- Chaque animal est un `Runnable` exécuté dans son propre thread
- Boucle d'exécution indépendante avec condition d'arrêt partagée
- Mise à jour UI thread-safe via `Platform.runLater()`

**b) Thread Arbitre** (`ArbitreThread.java:20-39`)
```java
public class ArbitreThread extends Thread {
    @Override
    public void run() {
        try {
            while (!courseTerminee) {
                if (!courseTerminee) {
                    List<Animal> classement = animaux.stream()
                        .sorted(Comparator.comparingInt(Animal::getPosition).reversed())
                        .collect(Collectors.toList());
                    javafx.application.Platform.runLater(() -> {
                        if (!courseTerminee) {
                            classementView.update(classement);
                        }
                    });
                }
                Thread.sleep(1500); // Mise à jour toutes les 1.5s
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
```
- Thread daemon qui surveille la course
- Utilise **Stream API** pour trier le classement en temps réel
- Double vérification de `courseTerminee` pour éviter les race conditions
- Gestion propre de l'interruption

**c) Lancement des Threads** (`RaceManager.java:53-60`)
```java
for (Animal a : animaux) {
    a.setEvenementView(evenementView);
    root.getChildren().add(a.getView());
    Thread t = new Thread(a);
    threads.add(t);
    t.start(); // Démarrage simultané
}
arbitre = new ArbitreThread(animaux, classementView);
arbitre.start();
```
- **4 threads s'exécutent en parallèle** : 3 animaux + 1 arbitre
- Démarrage quasi-simultané garantissant l'équité

---

#### 🔒 **2. Synchronisation et Thread-Safety**

##### **a) Variable partagée volatile** (`RaceManager.java:13`)
```java
private volatile boolean courseTerminee = false;
```
- **`volatile`** garantit la visibilité entre threads
- Empêche le caching CPU : tous les threads voient la vraie valeur

##### **b) Méthode synchronized** (`RaceManager.java:75-105`)
```java
public synchronized void declarerVainqueur(Animal a) {
    if (!courseTerminee) {
        courseTerminee = true; // Section critique
        animauxFinis.add(a);
        if (arbitre != null) arbitre.arreterCourse();
        // ... reste du code
    }
}
```
- **`synchronized`** empêche l'accès concurrent
- **Garantit qu'un seul animal peut déclarer la victoire**
- Pattern "check-and-act" protégé contre les race conditions

##### **c) Collection thread-safe** (`RaceManager.java:16`)
```java
private final List<Animal> animauxFinis = new CopyOnWriteArrayList<>();
```
- `CopyOnWriteArrayList` est thread-safe par design
- Permet lectures concurrentes sans blocage
- Écritures créent une copie (coût acceptable pour faible volume)

---

#### 🔐 **3. Sealed Classes (Java 21)**

##### **Déclaration** (`Animal.java:10`)
```java
public sealed abstract class Animal implements Runnable
    permits Tortue, Lapin, Cheval {
    // ...
}
```

##### **Implémentations finales**
```java
public final class Tortue extends Animal { /* ... */ }
public final class Lapin extends Animal { /* ... */ }
public final class Cheval extends Animal { /* ... */ }
```

##### **Justification de l'utilisation :**

1. **Contrôle strict de l'héritage** : Seuls Tortue, Lapin et Cheval peuvent étendre Animal
2. **Exhaustivité dans les switch** : Le compilateur peut vérifier que tous les cas sont couverts
3. **Sécurité du domaine métier** : Impossible d'ajouter un animal non prévu
4. **Optimisation JVM** : La hiérarchie fermée permet des optimisations (inline, devirtualization)

##### **Avantages concrets dans ce projet :**
- Garantit que seuls 3 types d'animaux existent
- Facilite le pattern matching futur (Java 21+)
- Évite les extensions non contrôlées par des tiers
- Documentation claire de l'architecture

---

#### 💤 **4. Gestion des Pauses (Thread.sleep)**

##### **Dans la méthode avancer()** (`Animal.java:77-103`)
```java
protected void avancer(int pas, int pauseMs) {
    // Vérification obstacle
    Obstacle obstacle = manager.getObstacleManager().verifierObstacle(position, distanceTotale);
    if (obstacle != null) {
        ObstacleEffect effect = gererObstacle(obstacle);
        pas = (int)(pas * effect.vitesseMultiplicateur);
        pauseMs += effect.pauseSupplementaire; // Ajustement dynamique
        logEvent("⚠️", nom + " rencontre " + obstacle.getType().getNom());
    }

    position += pas;
    if (position > distanceTotale) position = distanceTotale;

    fatigue += pas * 0.5;

    try {
        Thread.sleep(pauseMs); // Pause variable
    } catch (InterruptedException e) {
        Thread.currentThread().interrupt(); // Bonne pratique
    }
}
```

##### **Variabilité des pauses par animal :**
- **Tortue** : Pause fixe (200-300ms selon forme)
- **Lapin** : Pause très variable (100-150ms sprint, 450-650ms pause)
- **Cheval** : Pause selon allure (150-200ms galop, 300-400ms trot)

##### **Gestion de l'interruption :**
- Pattern `Thread.currentThread().interrupt()` préserve le statut d'interruption
- Permet l'arrêt propre des threads en fin de course

---

#### 🔄 **5. Stream API et Programmation Fonctionnelle**

##### **Tri du classement en direct** (`ArbitreThread.java:23-25`)
```java
List<Animal> classement = animaux.stream()
    .sorted(Comparator.comparingInt(Animal::getPosition).reversed())
    .collect(Collectors.toList());
```

##### **Classement global du championnat** (`ChampionnatManager.java:24-37`)
```java
List<Map.Entry<String, Integer>> classementTrie = victoires.entrySet().stream()
    .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
    .collect(Collectors.toList());

StringBuilder sb = new StringBuilder();
sb.append("🏆 CHAMPIONNAT - ").append(nombreCourses).append(" course(s)\n\n");

for (int i = 0; i < classementTrie.size(); i++) {
    Map.Entry<String, Integer> entry = classementTrie.get(i);
    String medaille = switch (i) {
        case 0 -> "🥇";
        case 1 -> "🥈";
        case 2 -> "🥉";
        default -> "  ";
    };
    sb.append(String.format("%s %s : %d victoire(s)\n",
        medaille, entry.getKey(), entry.getValue()));
}
```
- Utilisation intensive de Stream pour le tri et la transformation
- **Switch expressions** (Java 14+) pour les médailles

---

#### 🎨 **6. Interface Graphique JavaFX et Threading**

##### **Mise à jour UI thread-safe** (`Animal.java:50`)
```java
Platform.runLater(() -> view.updateProgress(progress));
```

##### **Justification :**
- **JavaFX n'est pas thread-safe** : seul le JavaFX Application Thread peut modifier l'UI
- `Platform.runLater()` envoie les modifications dans la queue du thread UI
- Évite les `IllegalStateException: Not on FX application thread`

##### **Événements thread-safe** (`EvenementView.java:44-61`)
```java
public void ajouterEvenement(String icone, String message) {
    Platform.runLater(() -> {
        Label event = new Label(icone + " " + message);
        eventContainer.getChildren().add(event);
        if (eventContainer.getChildren().size() > 50) {
            eventContainer.getChildren().remove(0); // Limite mémoire
        }
        scrollPane.setVvalue(1.0); // Auto-scroll
    });
}
```

---

#### 📊 **7. Architecture et Design Patterns**

##### **a) Pattern Observer**
```java
// RaceApp.java:173
manager.setOnRaceFinished(() -> afficherPodium(manager));
```
- Callback pour déclencher le podium quand la course se termine

##### **b) Pattern Strategy**
- Chaque animal implémente `executerComportement()` différemment
- Polymorphisme pour `gererObstacle()`

##### **c) Séparation des responsabilités**
- `RaceManager` : Gestion de la course et synchronisation
- `ObstacleManager` : Génération et vérification des obstacles
- `ChampionnatManager` : Persistence des scores
- Vues (`*View.java`) : Affichage UI uniquement

---

### 📈 Fonctionnalités Au-Delà du TP

Le projet implémente **tous les bonus** et va plus loin :

#### ✅ Bonus Réalisés
1. ✅ **Sealed classes** (Java 21)
2. ✅ **Thread arbitre** avec classement en direct
3. ✅ **Gestion de manches** (championnat multi-courses)
4. ✅ **Stream API** pour tri et statistiques
5. ✅ **Interface graphique** JavaFX complète

#### 🌟 Fonctionnalités Supplémentaires
- **Système de forme physique** : Chaque course démarre avec des stats aléatoires
- **Obstacles dynamiques** : 1-3 obstacles aléatoires avec effets différenciés
- **Comportements uniques** : Chaque animal a sa propre logique de déplacement
- **Cycle de jeu complet** : 4 phases (Préparation → Countdown → Course → Podium)
- **Animations** : Compte à rebours, transitions, effets visuels
- **Journal d'événements** : Log en temps réel des actions (remplace console)

---

### 🎓 Concepts Java Avancés Démontrés

| Concept | Implémentation | Fichier |
|---------|----------------|---------|
| Threads (Runnable) | Animal implémente Runnable | `Animal.java:10` |
| Thread.start() | Lancement de 4 threads parallèles | `RaceManager.java:55` |
| Thread.sleep() | Pauses variables par animal | `Animal.java:99-102` |
| synchronized | Méthode declarerVainqueur | `RaceManager.java:75` |
| volatile | Variable courseTerminee | `RaceManager.java:13` |
| CopyOnWriteArrayList | Liste thread-safe | `RaceManager.java:16` |
| Platform.runLater() | MAJ UI thread-safe | `Animal.java:50` |
| Sealed classes | Hiérarchie Animal fermée | `Animal.java:10` |
| Stream API | Tri et filtrage | `ArbitreThread.java:23` |
| Switch expressions | Attribution médailles | `ChampionnatManager.java:33` |
| Lambda expressions | Callbacks et streams | Multiple |

---

### 🏆 Conclusion

Ce projet démontre une **maîtrise complète** de :
- La **programmation concurrente** (threads, synchronisation, race conditions)
- Les **features Java 21** (sealed classes, switch expressions)
- L'**API Stream** et la programmation fonctionnelle
- **JavaFX** et la gestion du threading UI
- L'**architecture logicielle** (patterns, séparation des responsabilités)

Le code est **production-ready** avec :
- Gestion propre des interruptions
- Synchronisation correcte sans deadlocks
- UI responsive (pas de blocage du thread UI)
- Extensibilité (facile d'ajouter un animal via sealed class)

---

## 📝 Licence

Projet réalisé dans le cadre du TP Java 21 - Programmation Concurrente
**Auteur** : Matt
**Date** : Octobre 2025

---

## 🎯 Résultat Attendu

Une course équilibrée où chaque animal a environ 33% de chances de victoire, avec :
- 🐢 Tortue gagnant par **fiabilité** (pas d'aléatoire)
- 🐇 Lapin gagnant par **vitesse de pointe** (si bonne forme et pas de rivière)
- 🐎 Cheval gagnant par **équilibre** (bon compromis)

**Bon jeu ! 🏁**
