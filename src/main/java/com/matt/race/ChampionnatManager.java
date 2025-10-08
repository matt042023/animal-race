package com.matt.race;

import java.util.HashMap;
import java.util.Map;

/**
 * Gère le classement global sur plusieurs courses
 */
public class ChampionnatManager {

    private final Map<String, Integer> victoires = new HashMap<>();
    private int nombreCourses = 0;

    public ChampionnatManager() {
        // Initialiser les compteurs
        victoires.put("Tortue", 0);
        victoires.put("Lapin", 0);
        victoires.put("Cheval", 0);
    }

    /**
     * Enregistre une victoire
     */
    public void enregistrerVictoire(String nomAnimal) {
        victoires.put(nomAnimal, victoires.getOrDefault(nomAnimal, 0) + 1);
        nombreCourses++;
    }

    /**
     * Retourne le nombre de victoires d'un animal
     */
    public int getVictoires(String nomAnimal) {
        return victoires.getOrDefault(nomAnimal, 0);
    }

    /**
     * Retourne le nombre total de courses
     */
    public int getNombreCourses() {
        return nombreCourses;
    }

    /**
     * Génère le texte du classement global
     */
    public String getClassementGlobal() {
        StringBuilder sb = new StringBuilder();
        sb.append("🏁 CLASSEMENT GLOBAL (").append(nombreCourses).append(" course");
        if (nombreCourses > 1) sb.append("s");
        sb.append(")\n\n");

        // Trier par nombre de victoires
        victoires.entrySet().stream()
                .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
                .forEach(entry -> {
                    String symbole = switch (entry.getKey()) {
                        case "Tortue" -> "🐢";
                        case "Lapin" -> "🐇";
                        case "Cheval" -> "🐎";
                        default -> "";
                    };

                    String medaille = "";
                    if (victoires.values().stream().filter(v -> v > entry.getValue()).count() == 0) {
                        medaille = "🥇 ";
                    } else if (victoires.values().stream().filter(v -> v > entry.getValue()).count() == 1) {
                        medaille = "🥈 ";
                    } else if (victoires.values().stream().filter(v -> v > entry.getValue()).count() == 2) {
                        medaille = "🥉 ";
                    }

                    sb.append(medaille).append(symbole).append(" ")
                            .append(entry.getKey()).append(" — ")
                            .append(entry.getValue()).append(" victoire");
                    if (entry.getValue() > 1) sb.append("s");
                    sb.append("\n");
                });

        return sb.toString();
    }

    /**
     * Réinitialise les scores
     */
    public void reset() {
        victoires.clear();
        victoires.put("Tortue", 0);
        victoires.put("Lapin", 0);
        victoires.put("Cheval", 0);
        nombreCourses = 0;
    }
}
