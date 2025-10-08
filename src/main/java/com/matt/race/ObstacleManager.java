package com.matt.race;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Gère la génération et l'accès aux obstacles de la course
 */
public class ObstacleManager {

    private final List<Obstacle> obstacles = new ArrayList<>();
    private final Random random = new Random();

    /**
     * Génère aléatoirement 1 à 3 obstacles sur la piste
     */
    public void genererObstacles() {
        obstacles.clear();

        // Positions possibles : 10%, 25%, 50%, 75%
        int[] positionsPossibles = {10, 25, 50, 75};

        // Nombre d'obstacles : 1 à 3
        int nbObstacles = random.nextInt(3) + 1;

        // Mélanger les positions et prendre les n premières
        List<Integer> positionsChoisies = new ArrayList<>();
        for (int pos : positionsPossibles) {
            positionsChoisies.add(pos);
        }

        // Sélection aléatoire
        for (int i = 0; i < nbObstacles && !positionsChoisies.isEmpty(); i++) {
            int index = random.nextInt(positionsChoisies.size());
            int position = positionsChoisies.remove(index);

            // Type aléatoire
            Obstacle.TypeObstacle type = Obstacle.TypeObstacle.values()[
                random.nextInt(Obstacle.TypeObstacle.values().length)
            ];

            obstacles.add(new Obstacle(type, position));
        }

        System.out.println("\n🚧 === OBSTACLES DE LA COURSE ===");
        for (Obstacle obs : obstacles) {
            System.out.println("   " + obs);
        }
        System.out.println();
    }

    /**
     * Vérifie si un animal a atteint un obstacle
     * @param positionActuelle Position actuelle de l'animal (0-100)
     * @param distanceTotale Distance totale de la course
     * @return L'obstacle rencontré, ou null si aucun
     */
    public Obstacle verifierObstacle(int positionActuelle, int distanceTotale) {
        int pourcentage = (positionActuelle * 100) / distanceTotale;

        for (Obstacle obstacle : obstacles) {
            // Tolérance de ±2% pour détecter l'obstacle
            if (Math.abs(pourcentage - obstacle.getPosition()) <= 2) {
                return obstacle;
            }
        }

        return null;
    }

    public List<Obstacle> getObstacles() {
        return new ArrayList<>(obstacles);
    }
}
