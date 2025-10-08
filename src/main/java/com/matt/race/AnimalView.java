package com.matt.race;

import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Line;

public class AnimalView extends HBox {

    private final Label nameLabel;
    private final Pane lanePane;
    private final Label animalSymbol;
    private final double laneWidth = 450;

    public AnimalView(String nom, String symbole) { // ✅ String au lieu de char
        setSpacing(15);
        setStyle("-fx-padding: 10; -fx-background-color: white; -fx-background-radius: 8; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0, 0, 2);");

        nameLabel = new Label(nom);
        nameLabel.setStyle("-fx-min-width: 100px; -fx-font-size: 16px; -fx-font-weight: bold;");

        // ✅ Couloir de course
        lanePane = new Pane();
        lanePane.setPrefWidth(laneWidth);
        lanePane.setPrefHeight(40);
        lanePane.setStyle("-fx-background-color: #E8F5E9; -fx-border-color: #4CAF50; " +
                "-fx-border-width: 2; -fx-border-radius: 5; -fx-background-radius: 5;");

        // ✅ Lignes de démarcation
        for (int i = 1; i < 5; i++) {
            Line dashLine = new Line(i * laneWidth / 5, 0, i * laneWidth / 5, 40);
            dashLine.setStyle("-fx-stroke: #A5D6A7; -fx-stroke-width: 1; -fx-stroke-dash-array: 5 5;");
            lanePane.getChildren().add(dashLine);
        }

        // ✅ Symbole de l’animal (String)
        animalSymbol = new Label(symbole);
        animalSymbol.setStyle("-fx-font-size: 28px; -fx-scale-x: -1;");
        animalSymbol.setLayoutX(0);
        animalSymbol.setLayoutY(6);

        lanePane.getChildren().add(animalSymbol);

        getChildren().addAll(nameLabel, lanePane);
    }

    public void updateProgress(double progress) {
        double newX = progress * (laneWidth - 30); // -30 pour ne pas dépasser la ligne d’arrivée
        animalSymbol.setLayoutX(newX);
    }

    public void declareWinner() {
        setStyle("-fx-padding: 10; -fx-background-color: #FFD700; -fx-background-radius: 8; " +
                "-fx-effect: dropshadow(gaussian, rgba(255,215,0,0.5), 10, 0, 0, 0);");
        nameLabel.setStyle("-fx-min-width: 100px; -fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #D4AF37;");
        lanePane.setStyle("-fx-background-color: #FFF9C4; -fx-border-color: #FFD700; " +
                "-fx-border-width: 3; -fx-border-radius: 5; -fx-background-radius: 5;");
        animalSymbol.setStyle("-fx-font-size: 34px; -fx-text-fill: #D4AF37;");
    }
}
