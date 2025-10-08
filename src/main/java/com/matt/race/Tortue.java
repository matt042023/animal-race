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

        // Vitesse constante basée UNIQUEMENT sur la forme du jour
        // Forme élevée = plus rapide
        if (formeDuJour >= 70) {
            vitesseFixe = 4;      // 4 pas
            pauseFixe = 200;      // 200ms
            System.out.println("🐢 Tortue en EXCELLENTE forme : vitesse constante 4 pas/200ms");
        } else if (formeDuJour >= 40) {
            vitesseFixe = 3;      // 3 pas
            pauseFixe = 250;      // 250ms
            System.out.println("🐢 Tortue en forme MOYENNE : vitesse constante 3 pas/250ms");
        } else {
            vitesseFixe = 2;      // 2 pas
            pauseFixe = 300;      // 300ms
            System.out.println("🐢 Tortue en forme FAIBLE : vitesse constante 2 pas/300ms");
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
