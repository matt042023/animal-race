package com.matt.race;

/**
 * CHEVAL - Stratégie : Alternance galop/trot avec fatigue
 *
 * Mathématiques d'équilibrage :
 * - Galop : 5 pas, 150ms
 * - Trot : 3 pas, 300ms
 * - Alternance basée sur forme et fatigue
 * - Temps cible : 10-14s selon forme et obstacles
 */
public final class Cheval extends Animal {

    private enum Allure { GALOP, TROT }
    private Allure allureActuelle = Allure.GALOP;
    private int toursEnAllure = 0;

    public Cheval(RaceManager manager, AnimalView view) {
        super("Cheval", "🐎", manager, view, 4.0, 0.6, 0.6);
    }

    public Cheval(RaceManager manager, AnimalView view, int formePredefinie) {
        super("Cheval", "🐎", manager, view, 4.0, 0.6, 0.6, formePredefinie);
    }

    @Override
    protected void executerComportement() {
        toursEnAllure++;

        // Durée en galop/trot selon la forme
        int dureGalop, dureTrot;

        if (formeDuJour >= 70) {
            dureGalop = 6;  // Galope plus longtemps
            dureTrot = 3;   // Trotte moins
        } else if (formeDuJour >= 40) {
            dureGalop = 4;
            dureTrot = 4;   // Équilibré
        } else {
            dureGalop = 3;  // Galope peu
            dureTrot = 6;   // Trotte plus
        }

        // Changement d'allure
        if (allureActuelle == Allure.GALOP && toursEnAllure >= dureGalop) {
            logEvent("🏃", "Cheval passe au trot");
            allureActuelle = Allure.TROT;
            toursEnAllure = 0;
        } else if (allureActuelle == Allure.TROT && toursEnAllure >= dureTrot) {
            logEvent("💨", "Cheval reprend le galop !");
            allureActuelle = Allure.GALOP;
            toursEnAllure = 0;
        }

        // Exécution selon l'allure
        if (allureActuelle == Allure.GALOP) {
            int pas = 5;
            int pause = 150 + random.nextInt(50); // 150-200ms
            avancer(pas, pause);
        } else {
            int pas = 3;
            int pause = 300 + random.nextInt(100); // 300-400ms
            avancer(pas, pause);
        }
    }

    @Override
    protected ObstacleEffect gererObstacle(Obstacle obstacle) {
        return switch (obstacle.getType()) {
            case BUCHE -> new ObstacleEffect(1.0, 0, "enjambe facilement");
            case HAIE -> new ObstacleEffect(0.8, 300, "doit sauter (ralentit)");
            case RIVIERE -> new ObstacleEffect(0.7, 500, "traverse avec prudence");
        };
    }
}
