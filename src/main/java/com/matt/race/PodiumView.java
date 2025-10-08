package com.matt.race;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class PodiumView extends VBox {

    public PodiumView(Animal premier, Animal deuxieme, Animal troisieme, Runnable onRestart) {
        setAlignment(Pos.CENTER);
        setSpacing(20);
        setStyle("-fx-padding: 30; -fx-background-color: rgba(255, 255, 255, 0.95); " +
                "-fx-background-radius: 15; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 15, 0, 0, 5);");

        // Titre du podium
        Label titre = new Label("🏆 PODIUM 🏆");
        titre.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; " +
                "-fx-text-fill: linear-gradient(to right, #FFD700, #FFA500); " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 3, 0, 0, 2);");

        // Container pour les 3 places
        HBox podiumContainer = new HBox(15);
        podiumContainer.setAlignment(Pos.BOTTOM_CENTER);

        // 2ème place (à gauche)
        VBox secondPlace = createPodiumPlace(deuxieme, "2", "#C0C0C0", 140, "🥈");

        // 1ère place (au centre, plus haute)
        VBox firstPlace = createPodiumPlace(premier, "1", "#FFD700", 180, "🥇");

        // 3ème place (à droite)
        VBox thirdPlace = createPodiumPlace(troisieme, "3", "#CD7F32", 110, "🥉");

        podiumContainer.getChildren().addAll(secondPlace, firstPlace, thirdPlace);

        // Bouton relancer
        Button restartButton = new Button("🔄 RELANCER UNE COURSE");
        restartButton.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; " +
                "-fx-background-color: #4CAF50; -fx-text-fill: white; " +
                "-fx-padding: 15 30; -fx-background-radius: 25; -fx-cursor: hand; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 5, 0, 0, 2);");
        restartButton.setOnMouseEntered(e -> restartButton.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; " +
                "-fx-background-color: #45a049; -fx-text-fill: white; " +
                "-fx-padding: 15 30; -fx-background-radius: 25; -fx-cursor: hand; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 8, 0, 0, 3);"));
        restartButton.setOnMouseExited(e -> restartButton.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; " +
                "-fx-background-color: #4CAF50; -fx-text-fill: white; " +
                "-fx-padding: 15 30; -fx-background-radius: 25; -fx-cursor: hand; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 5, 0, 0, 2);"));
        restartButton.setOnAction(e -> onRestart.run());

        getChildren().addAll(titre, podiumContainer, restartButton);
    }

    private VBox createPodiumPlace(Animal animal, String position, String color, double height, String medal) {
        VBox placeBox = new VBox(10);
        placeBox.setAlignment(Pos.CENTER);
        placeBox.setStyle("-fx-padding: 15; -fx-background-color: " + color + "; " +
                "-fx-background-radius: 10 10 0 0; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 8, 0, 0, 3);");
        placeBox.setPrefHeight(height);
        placeBox.setMinWidth(120);

        // Médaille
        Label medalLabel = new Label(medal);
        medalLabel.setStyle("-fx-font-size: 36px;");

        // Symbole de l'animal
        Label animalSymbol = new Label(animal.getSymbole());
        animalSymbol.setStyle("-fx-font-size: 42px; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 3, 0, 0, 2);");

        // Nom de l'animal
        Label animalName = new Label(animal.getNom());
        animalName.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; " +
                "-fx-text-fill: white; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 2, 0, 0, 1);");

        // Position
        Label positionLabel = new Label(position);
        positionLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; " +
                "-fx-text-fill: white; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 2, 0, 0, 1);");

        placeBox.getChildren().addAll(medalLabel, animalSymbol, animalName, positionLabel);
        return placeBox;
    }
}
