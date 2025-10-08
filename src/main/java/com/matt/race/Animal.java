package com.matt.race;

import javafx.application.Platform;
import java.util.Random;

/**
 * Classe sealed représentant un animal de course.
 * Utilise les sealed classes de Java 21 pour restreindre l'héritage.
 */
public sealed abstract class Animal implements Runnable permits Tortue, Lapin, Cheval {
    protected final String nom;
    protected final String symbole;
    protected int position = 0;
    protected int positionPrecedente = 0; // Pour détecter les obstacles
    protected final int distanceTotale = 100;
    protected final Random random = new Random();
    protected final RaceManager manager;
    protected final AnimalView view;
    protected EvenementView evenementView; // Pour envoyer les événements à l'UI

    // Nouvelles caractéristiques
    protected final int formeDuJour; // 0 à 100
    protected double fatigue = 0; // Augmente avec l'effort
    protected final double endurance; // Résistance à la fatigue
    protected final double vitesseBase;
    protected final double recuperation; // Vitesse de récupération

    protected Animal(String nom, String symbole, RaceManager manager, AnimalView view,
                     double vitesseBase, double endurance, double recuperation) {
        this(nom, symbole, manager, view, vitesseBase, endurance, recuperation, -1);
    }

    protected Animal(String nom, String symbole, RaceManager manager, AnimalView view,
                     double vitesseBase, double endurance, double recuperation, int formePredefinie) {
        this.nom = nom;
        this.symbole = symbole;
        this.manager = manager;
        this.view = view;
        this.vitesseBase = vitesseBase;
        this.endurance = endurance;
        this.recuperation = recuperation;
        this.formeDuJour = (formePredefinie >= 0 && formePredefinie <= 100) ? formePredefinie : random.nextInt(101);
    }

    @Override
    public void run() {
        while (!manager.isCourseTerminee() && position < distanceTotale) {
            positionPrecedente = position;

            // Comportement spécifique de l'animal
            executerComportement();

            // Mise à jour visuelle
            double progress = (double) position / distanceTotale;
            Platform.runLater(() -> view.updateProgress(progress));
        }

        if (!manager.isCourseTerminee()) {
            manager.declarerVainqueur(this);
        }
    }

    /**
     * Définit la vue des événements
     */
    public void setEvenementView(EvenementView view) {
        this.evenementView = view;
    }

    /**
     * Envoie un événement à l'UI
     */
    protected void logEvent(String icone, String message) {
        if (evenementView != null) {
            evenementView.ajouterEvenement(icone, message);
        }
    }

    /**
     * Logique de déplacement avec gestion des obstacles
     */
    protected void avancer(int pas, int pauseMs) {
        // Vérifier obstacle AVANT d'avancer
        Obstacle obstacle = manager.getObstacleManager().verifierObstacle(position, distanceTotale);

        if (obstacle != null) {
            // Appliquer l'effet de l'obstacle
            ObstacleEffect effect = gererObstacle(obstacle);
            pas = (int)(pas * effect.vitesseMultiplicateur);
            pauseMs += effect.pauseSupplementaire;

            logEvent("⚠️", nom + " rencontre " + obstacle.getType().getNom() + " → " + effect.message);
        }

        // Avancer
        position += pas;
        if (position > distanceTotale) position = distanceTotale;

        // Augmenter la fatigue
        fatigue += pas * 0.5;

        // Pause
        try {
            Thread.sleep(pauseMs);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Comportement spécifique de chaque animal
     */
    protected abstract void executerComportement();

    /**
     * Gère la réaction de l'animal à un obstacle
     */
    protected abstract ObstacleEffect gererObstacle(Obstacle obstacle);

    /**
     * Classe interne pour les effets d'obstacles
     */
    protected static class ObstacleEffect {
        double vitesseMultiplicateur = 1.0;
        int pauseSupplementaire = 0;
        String message = "";

        ObstacleEffect(double vitesseMulti, int pause, String msg) {
            this.vitesseMultiplicateur = vitesseMulti;
            this.pauseSupplementaire = pause;
            this.message = msg;
        }
    }

    public String getNom() { return nom; }
    public String getSymbole() { return symbole; }
    public AnimalView getView() { return view; }
    public int getPosition() { return position; }
    public int getFormeDuJour() { return formeDuJour; }
}
