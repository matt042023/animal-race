package com.matt.race;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.List;

public class RaceApp extends Application {

    private RaceManager manager;
    private VBox raceContainer;
    private ClassementView classementView;

    @Override
    public void start(Stage primaryStage) {
        VBox root = new VBox(20);
        root.setAlignment(Pos.TOP_CENTER);
        root.setStyle("-fx-padding: 30; " +
                "-fx-background-color: linear-gradient(to bottom, #667eea 0%, #764ba2 100%);");

        Label title = new Label("🏁 COURSE D'ANIMAUX 🏁");
        title.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-text-fill: white; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 5, 0, 0, 2);");

        Button startButton = new Button("▶ DÉMARRER LA COURSE");
        startButton.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-background-color: #4CAF50; " +
                "-fx-text-fill: white; -fx-padding: 15 30; -fx-background-radius: 25; -fx-cursor: hand;");
        startButton.setOnMouseEntered(e -> startButton.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; " +
                "-fx-background-color: #45a049; -fx-text-fill: white; -fx-padding: 15 30; -fx-background-radius: 25; -fx-cursor: hand;"));
        startButton.setOnMouseExited(e -> startButton.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; " +
                "-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-padding: 15 30; -fx-background-radius: 25; -fx-cursor: hand;"));

        HBox mainContainer = new HBox(20);
        mainContainer.setAlignment(Pos.TOP_CENTER);

        // Auto redimensionnement dynamique
        mainContainer.widthProperty().addListener((obs, oldVal, newVal) -> primaryStage.sizeToScene());
        mainContainer.heightProperty().addListener((obs, oldVal, newVal) -> primaryStage.sizeToScene());

        raceContainer = new VBox(15);
        raceContainer.setAlignment(Pos.CENTER);

        classementView = new ClassementView();
        classementView.setVisible(false);

        mainContainer.getChildren().addAll(raceContainer, classementView);

        startButton.setOnAction(e -> {
            lancerNouvelleRace();
            startButton.setDisable(true);
        });

        root.getChildren().addAll(title, startButton, mainContainer);

        Scene scene = new Scene(root);
        primaryStage.setTitle("Course d'Animaux - JavaFX");
        primaryStage.setScene(scene);
        primaryStage.setResizable(true);
        primaryStage.sizeToScene();
        primaryStage.show();
    }

    private void lancerNouvelleRace() {
        raceContainer.getChildren().clear();
        classementView.setVisible(true);

        manager = new RaceManager(raceContainer, classementView);
        manager.setOnRaceFinished(this::lancerNouvelleRace);

        List<Animal> animaux = List.of(
                new Tortue(manager, new AnimalView("Tortue", "🐢")),
                new Lapin(manager, new AnimalView("Lapin", "🐇")),
                new Cheval(manager, new AnimalView("Cheval", "🐎"))
        );

        manager.lancerCourse(animaux);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
