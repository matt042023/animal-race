package com.matt.race;

/**
 * Représente un obstacle sur la piste de course
 */
public class Obstacle {

    public enum TypeObstacle {
        BUCHE("🪵 Buche"),
        HAIE("🚧 Haie"),
        RIVIERE("💧 Rivière");

        private final String nom;

        TypeObstacle(String nom) {
            this.nom = nom;
        }

        public String getNom() {
            return nom;
        }
    }

    private final TypeObstacle type;
    private final int position; // Position en % de la distance totale

    public Obstacle(TypeObstacle type, int position) {
        this.type = type;
        this.position = position;
    }

    public TypeObstacle getType() {
        return type;
    }

    public int getPosition() {
        return position;
    }

    @Override
    public String toString() {
        return type.getNom() + " à " + position + "%";
    }
}
