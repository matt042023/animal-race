package com.matt.race;

import javafx.animation.FadeTransition;
import javafx.animation.PauseTransition;
import javafx.animation.SequentialTransition;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.List;

/**
 * Application principale avec cycle complet : Préparation → Course → Podium → Préparation
 */
public class RaceApp extends Application {

    private Stage primaryStage;
    private VBox root;
    private VBox contentContainer;
    private HBox raceContainer;
    private ClassementView classementView;
    private EvenementView evenementView;
    private ChampionnatManager championnatManager;

    // Formes des animaux pour la course actuelle
    private int formeTortue;
    private int formeLapin;
    private int formeCheval;

    // Animaux de la course actuelle
    private List<Animal> animauxActuels;

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;
        championnatManager = new ChampionnatManager();

        root = new VBox(20);
        root.setAlignment(Pos.TOP_CENTER);
        root.setStyle("-fx-padding: 30; " +
                "-fx-background-color: linear-gradient(to bottom, #667eea 0%, #764ba2 100%);");

        Label title = new Label("🏁 COURSE D'ANIMAUX 🏁");
        title.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-text-fill: white; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 5, 0, 0, 2);");

        contentContainer = new VBox(15);
        contentContainer.setAlignment(Pos.CENTER);

        root.getChildren().addAll(title, contentContainer);

        Scene scene = new Scene(root, 1200, 800);
        primaryStage.setTitle("Course d'Animaux - JavaFX + Threads");
        primaryStage.setScene(scene);
        primaryStage.setResizable(true);
        primaryStage.show();

        // Démarrer par la phase de préparation
        afficherPreparation();
    }

    /**
     * PHASE 1 : Affiche les formes physiques et le bouton "Lancer la course"
     */
    private void afficherPreparation() {
        contentContainer.getChildren().clear();

        VBox preparationBox = new VBox(20);
        preparationBox.setAlignment(Pos.CENTER);

        Label prepareTitle = new Label("📋 PRÉPARATION DE LA COURSE");
        prepareTitle.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: white;");

        // Générer les formes aléatoires pour cette course
        formeTortue = (int) (Math.random() * 101);
        formeLapin = (int) (Math.random() * 101);
        formeCheval = (int) (Math.random() * 101);

        // Afficher les cartes de forme
        FormeView tortueForm = new FormeView("Tortue", "🐢", formeTortue);
        FormeView lapinForm = new FormeView("Lapin", "🐇", formeLapin);
        FormeView chevalForm = new FormeView("Cheval", "🐎", formeCheval);

        // Bouton lancer
        Button launchButton = new Button("▶ LANCER LA COURSE");
        launchButton.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-background-color: #4CAF50; " +
                "-fx-text-fill: white; -fx-padding: 15 40; -fx-background-radius: 25; -fx-cursor: hand; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 5, 0, 0, 2);");
        launchButton.setOnMouseEntered(e -> launchButton.setStyle("-fx-font-size: 19px; -fx-font-weight: bold; -fx-background-color: #45a049; " +
                "-fx-text-fill: white; -fx-padding: 15 40; -fx-background-radius: 25; -fx-cursor: hand; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 8, 0, 0, 3);"));
        launchButton.setOnMouseExited(e -> launchButton.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-background-color: #4CAF50; " +
                "-fx-text-fill: white; -fx-padding: 15 40; -fx-background-radius: 25; -fx-cursor: hand; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 5, 0, 0, 2);"));

        launchButton.setOnAction(e -> {
            launchButton.setDisable(true);
            demarrerAvecCompteRebours();
        });

        preparationBox.getChildren().addAll(prepareTitle, tortueForm, lapinForm, chevalForm, launchButton);
        contentContainer.getChildren().add(preparationBox);
    }

    /**
     * PHASE 2 : Compte à rebours 3...2...1...GO!
     */
    private void demarrerAvecCompteRebours() {
        contentContainer.getChildren().clear();

        Label countdown = new Label("3");
        countdown.setStyle("-fx-font-size: 120px; -fx-font-weight: bold; -fx-text-fill: white; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.7), 15, 0, 0, 5);");

        contentContainer.getChildren().add(countdown);

        // Animation 3 → 2 → 1 → GO!
        PauseTransition pause1 = new PauseTransition(Duration.seconds(1));
        pause1.setOnFinished(e -> countdown.setText("2"));

        PauseTransition pause2 = new PauseTransition(Duration.seconds(1));
        pause2.setOnFinished(e -> countdown.setText("1"));

        PauseTransition pause3 = new PauseTransition(Duration.seconds(1));
        pause3.setOnFinished(e -> {
            countdown.setText("GO!");
            countdown.setStyle("-fx-font-size: 120px; -fx-font-weight: bold; -fx-text-fill: #4CAF50; " +
                    "-fx-effect: dropshadow(gaussian, rgba(76,175,80,0.9), 20, 0, 0, 5);");
        });

        PauseTransition pause4 = new PauseTransition(Duration.seconds(0.8));
        pause4.setOnFinished(e -> lancerCourse());

        SequentialTransition sequence = new SequentialTransition(pause1, pause2, pause3, pause4);
        sequence.play();
    }

    /**
     * PHASE 3 : Course en direct
     */
    private void lancerCourse() {
        contentContainer.getChildren().clear();

        // Container principal
        raceContainer = new HBox(20);
        raceContainer.setAlignment(Pos.TOP_CENTER);

        // Zone de course
        VBox raceZone = new VBox(15);
        raceZone.setAlignment(Pos.CENTER);

        // Classement et événements
        VBox sidePanel = new VBox(15);
        sidePanel.setAlignment(Pos.TOP_CENTER);

        classementView = new ClassementView();
        evenementView = new EvenementView();

        sidePanel.getChildren().addAll(classementView, evenementView);

        raceContainer.getChildren().addAll(raceZone, sidePanel);
        contentContainer.getChildren().add(raceContainer);

        // Créer le RaceManager
        RaceManager manager = new RaceManager(raceZone, classementView, evenementView);
        manager.setOnRaceFinished(() -> afficherPodium(manager));

        // Créer les animaux avec les formes prédéfinies et le bon manager
        Tortue tortue = new Tortue(manager, new AnimalView("Tortue", "🐢"), formeTortue);
        Lapin lapin = new Lapin(manager, new AnimalView("Lapin", "🐇"), formeLapin);
        Cheval cheval = new Cheval(manager, new AnimalView("Cheval", "🐎"), formeCheval);

        animauxActuels = List.of(tortue, lapin, cheval);

        // Lancer la course
        manager.lancerCourse(animauxActuels);
    }

    /**
     * PHASE 4 : Podium final
     */
    private void afficherPodium(RaceManager manager) {
        System.out.println("🏆 Méthode afficherPodium() appelée");

        // Attendre un peu pour voir le vainqueur déclaré
        PauseTransition pause = new PauseTransition(Duration.seconds(1.5));
        pause.setOnFinished(e -> {
            System.out.println("🎬 Début affichage du podium après pause");
            contentContainer.getChildren().clear();

            // Récupérer les 3 premiers
            List<Animal> classement = new ArrayList<>(animauxActuels);
            classement.sort((a1, a2) -> Integer.compare(a2.getPosition(), a1.getPosition()));

            Animal premier = classement.get(0);
            Animal deuxieme = classement.size() > 1 ? classement.get(1) : premier;
            Animal troisieme = classement.size() > 2 ? classement.get(2) : deuxieme;

            System.out.println("🥇 Premier: " + premier.getNom());
            System.out.println("🥈 Deuxième: " + deuxieme.getNom());
            System.out.println("🥉 Troisième: " + troisieme.getNom());

            // Enregistrer la victoire
            championnatManager.enregistrerVictoire(premier.getNom());

            // Créer le podium
            PodiumView podium = new PodiumView(
                    premier, deuxieme, troisieme,
                    this::afficherPreparation,  // Callback pour préparer nouvelle course
                    championnatManager.getClassementGlobal()
            );

            System.out.println("✅ Podium créé, ajout au contentContainer");
            contentContainer.getChildren().add(podium);
            System.out.println("✅ Podium ajouté, nombre d'enfants dans contentContainer: " + contentContainer.getChildren().size());
        });
        pause.play();
        System.out.println("⏱️ PauseTransition démarrée");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
