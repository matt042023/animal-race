package com.matt.race;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;

/**
 * Affiche les événements de la course en temps réel
 */
public class EvenementView extends VBox {

    private final VBox eventContainer;
    private final ScrollPane scrollPane;

    public EvenementView() {
        setSpacing(10);
        setPadding(new Insets(15));
        setStyle("-fx-background-color: rgba(255, 255, 255, 0.9); " +
                "-fx-background-radius: 10; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 8, 0, 0, 3);");
        setMaxWidth(400);
        setMinWidth(400);

        Label titre = new Label("📋 JOURNAL DE COURSE");
        titre.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #333;");

        eventContainer = new VBox(5);
        eventContainer.setPadding(new Insets(10));
        eventContainer.setStyle("-fx-background-color: #f5f5f5; -fx-background-radius: 5;");

        scrollPane = new ScrollPane(eventContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefHeight(300);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");

        getChildren().addAll(titre, scrollPane);
    }

    /**
     * Ajoute un événement au journal
     */
    public void ajouterEvenement(String icone, String message) {
        Platform.runLater(() -> {
            Label event = new Label(icone + " " + message);
            event.setStyle("-fx-font-size: 12px; -fx-font-family: 'Consolas', monospace; " +
                    "-fx-padding: 3; -fx-text-fill: #000000;");
            event.setWrapText(true);

            eventContainer.getChildren().add(event);

            // Limiter à 50 événements
            if (eventContainer.getChildren().size() > 50) {
                eventContainer.getChildren().remove(0);
            }

            // Scroll automatique vers le bas
            scrollPane.setVvalue(1.0);
        });
    }

    /**
     * Efface tous les événements
     */
    public void clear() {
        Platform.runLater(() -> eventContainer.getChildren().clear());
    }
}
