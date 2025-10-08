package com.matt.race;

/**
 * TORTUE - Stratégie : Lente et constante (jamais de pause)
 *
 * Philosophie : "Lent et régulier gagne la course"
 * - Vitesse FIXE définie par la forme au début
 * - AUCUNE pause, AUCUNE sieste, AUCUN ralentissement
 * - Même les obstacles ne l'arrêtent pas
 * - Temps cible : 10-14s selon forme uniquement
 */
public final class Tortue extends Animal {

    private final int vitesseFixe;
    private final int pauseFixe;

    public Tortue(RaceManager manager, AnimalView view) {
        super("Tortue", "🐢", manager, view, 3.0, 1.0, 1.0);
        this.vitesseFixe = calculerVitesse();
        this.pauseFixe = calculerPause();
    }

    public Tortue(RaceManager manager, AnimalView view, int formePredefinie) {
        super("Tortue", "🐢", manager, view, 3.0, 1.0, 1.0, formePredefinie);
        this.vitesseFixe = calculerVitesse();
        this.pauseFixe = calculerPause();
    }

    private int calculerVitesse() {
        // Vitesse constante basée UNIQUEMENT sur la forme du jour
        if (formeDuJour >= 70) {
            return 4;      // 4 pas
        } else if (formeDuJour >= 40) {
            return 3;      // 3 pas
        } else {
            return 2;      // 2 pas
        }
    }

    private int calculerPause() {
        if (formeDuJour >= 70) {
            return 200;      // 200ms
        } else if (formeDuJour >= 40) {
            return 250;      // 250ms
        } else {
            return 300;      // 300ms
        }
    }

    @Override
    protected void executerComportement() {
        // Mouvement constant : JAMAIS de pause, JAMAIS de sieste
        // La tortue avance comme un métronome
        avancer(vitesseFixe, pauseFixe);
    }

    @Override
    protected ObstacleEffect gererObstacle(Obstacle obstacle) {
        // La tortue ignore TOUS les obstacles - elle continue imperturbablement
        return switch (obstacle.getType()) {
            case BUCHE -> new ObstacleEffect(1.0, 0, "continue sans ralentir");
            case HAIE -> new ObstacleEffect(1.0, 0, "passe en dessous");
            case RIVIERE -> new ObstacleEffect(1.0, 0, "traverse sans s'arrêter");
        };
    }
}
