package com.matt.race;

/**
 * LAPIN - Stratégie : Sprints explosifs + pauses imprévisibles
 *
 * Mathématiques d'équilibrage :
 * - Sprint : 6 pas, 100ms
 * - Pause : 2 pas, 500ms
 * - Ratio sprint/pause basé sur forme
 * - Temps cible : 10-14s selon forme et obstacles
 */
public final class Lapin extends Animal {

    private int compteurMouvements = 0;

    public Lapin(RaceManager manager, AnimalView view) {
        super("Lapin", "🐇", manager, view, 5.0, 0.5, 0.8);
    }

    public Lapin(RaceManager manager, AnimalView view, int formePredefinie) {
        super("Lapin", "🐇", manager, view, 5.0, 0.5, 0.8, formePredefinie);
    }

    @Override
    protected void executerComportement() {
        compteurMouvements++;

        // Probabilité de sprint basée sur la forme
        int probaSprintPourcent;

        if (formeDuJour >= 70) {
            probaSprintPourcent = 70; // 70% sprints
        } else if (formeDuJour >= 40) {
            probaSprintPourcent = 50; // 50% sprints
        } else {
            probaSprintPourcent = 30; // 30% sprints (fatigué)
        }

        boolean doitSprinter = random.nextInt(100) < probaSprintPourcent;

        if (doitSprinter) {
            // SPRINT
            int sprint = 6; // Toujours 6 pas
            int pause = 100 + random.nextInt(50); // 100-150ms
            logEvent("💨", "Lapin SPRINT (" + sprint + " pas) !");
            avancer(sprint, pause);
        } else {
            // PAUSE LONGUE
            int pas = 2;
            int pause = 450 + random.nextInt(200); // 450-650ms
            logEvent("😴", "Lapin fait une pause...");
            avancer(pas, pause);
        }
    }

    @Override
    protected ObstacleEffect gererObstacle(Obstacle obstacle) {
        return switch (obstacle.getType()) {
            case BUCHE -> new ObstacleEffect(1.0, 0, "saute facilement !");
            case HAIE -> new ObstacleEffect(1.0, 0, "saute facilement !");
            case RIVIERE -> new ObstacleEffect(0.4, 1000, "DÉTESTE L'EAU !");
        };
    }
}
