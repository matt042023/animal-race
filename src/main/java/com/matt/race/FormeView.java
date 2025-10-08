package com.matt.race;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 * Affiche la forme physique d'un animal avant la course
 */
public class FormeView extends HBox {

    public FormeView(String nom, String symbole, int forme) {
        setSpacing(15);
        setPadding(new Insets(15));
        setAlignment(Pos.CENTER_LEFT);
        setStyle("-fx-background-color: white; -fx-background-radius: 10; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 8, 0, 0, 3);");
        setMinWidth(500);

        // Symbole
        Label symboleLabel = new Label(symbole);
        symboleLabel.setStyle("-fx-font-size: 40px;");

        // Infos
        VBox infoBox = new VBox(8);
        infoBox.setAlignment(Pos.CENTER_LEFT);

        Label nomLabel = new Label(nom);
        nomLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        // Barre de forme
        ProgressBar formeBar = new ProgressBar(forme / 100.0);
        formeBar.setPrefWidth(300);
        formeBar.setPrefHeight(20);

        // Couleur selon forme
        String couleur;
        String etat;
        if (forme >= 70) {
            couleur = "linear-gradient(to right, #4CAF50, #8BC34A)";
            etat = "EXCELLENT";
        } else if (forme >= 40) {
            couleur = "linear-gradient(to right, #FF9800, #FFC107)";
            etat = "MOYEN";
        } else {
            couleur = "linear-gradient(to right, #F44336, #FF5722)";
            etat = "FAIBLE";
        }

        formeBar.setStyle("-fx-accent: " + couleur + ";");

        Label formeLabel = new Label("Forme : " + forme + "% — " + etat);
        formeLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; " +
                "-fx-text-fill: " + (forme >= 70 ? "#4CAF50" : forme >= 40 ? "#FF9800" : "#F44336") + ";");

        infoBox.getChildren().addAll(nomLabel, formeBar, formeLabel);

        getChildren().addAll(symboleLabel, infoBox);
    }
}
