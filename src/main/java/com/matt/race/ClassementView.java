package com.matt.race;

import javafx.animation.FadeTransition;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.util.Duration;
import java.util.List;

public class ClassementView extends VBox {

    private final Label titre;
    private final Label contenu;

    public ClassementView() {
        setSpacing(10);
        setStyle("-fx-padding: 15; -fx-background-color: rgba(255,255,255,0.85); " +
                "-fx-background-radius: 12; -fx-border-color: gold; -fx-border-radius: 12; " +
                "-fx-border-width: 3; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 10, 0, 0, 3);");
        setMinWidth(300);
        setMaxWidth(300);

        titre = new Label("📊 CLASSEMENT EN DIRECT");
        titre.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #4A148C;");

        contenu = new Label("En attente du départ...");
        contenu.setStyle("-fx-font-family: 'Courier New'; -fx-font-size: 14px; -fx-text-fill: #333;");
        contenu.setWrapText(true);

        getChildren().addAll(titre, contenu);
    }

    public void update(List<Animal> classement) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < classement.size(); i++) {
            Animal a = classement.get(i);
            String medaille = switch (i) {
                case 0 -> "🥇";
                case 1 -> "🥈";
                case 2 -> "🥉";
                default -> "🏃";
            };
            sb.append(String.format("%s %d. %s %s - %d/100\n",
                    medaille, i + 1, a.getSymbole(), a.getNom(), a.getPosition()));
        }

        contenu.setText(sb.toString());

        FadeTransition ft = new FadeTransition(Duration.millis(500), this);
        ft.setFromValue(0.6);
        ft.setToValue(1.0);
        ft.play();
    }
}
