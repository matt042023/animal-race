package com.matt.race;

import javafx.application.Platform;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class RaceManager {

    private volatile boolean courseTerminee = false;
    private final VBox root;
    private final List<Thread> threads = new ArrayList<>();
    private final List<Animal> animauxFinis = new CopyOnWriteArrayList<>();
    private Runnable onRaceFinished;
    private List<Animal> tousLesAnimaux;
    private ArbitreThread arbitre;
    private final ClassementView classementView;
    private final ObstacleManager obstacleManager;
    private final EvenementView evenementView;

    public RaceManager(VBox root, ClassementView classementView, EvenementView evenementView) {
        this.root = root;
        this.classementView = classementView;
        this.evenementView = evenementView;
        this.obstacleManager = new ObstacleManager();
    }

    public void setOnRaceFinished(Runnable callback) {
        this.onRaceFinished = callback;
    }

    public void lancerCourse(List<Animal> animaux) {
        courseTerminee = false;
        threads.clear();
        animauxFinis.clear();
        tousLesAnimaux = new ArrayList<>(animaux);

        // Effacer les anciens événements
        evenementView.clear();

        // Générer les obstacles
        obstacleManager.genererObstacles();

        evenementView.ajouterEvenement("🏁", "=== DÉPART DE LA COURSE ===");

        // Afficher les obstacles générés
        if (!obstacleManager.getObstacles().isEmpty()) {
            evenementView.ajouterEvenement("🚧", "Obstacles placés sur la piste :");
            for (Obstacle obs : obstacleManager.getObstacles()) {
                evenementView.ajouterEvenement("  ", obs.toString());
            }
        }

        // Connecter les animaux à la vue des événements
        for (Animal a : animaux) {
            a.setEvenementView(evenementView);
            root.getChildren().add(a.getView());
            Thread t = new Thread(a);
            threads.add(t);
            t.start();
        }

        // Démarrage du thread arbitre pour le classement en direct
        arbitre = new ArbitreThread(animaux, classementView);
        arbitre.start();
    }

    public ObstacleManager getObstacleManager() {
        return obstacleManager;
    }

    public synchronized void declarerVainqueur(Animal a) {
        if (!courseTerminee) {
            courseTerminee = true;
            animauxFinis.add(a);

            System.out.println("🏁 VAINQUEUR DÉCLARÉ : " + a.getNom());

            if (arbitre != null) arbitre.arreterCourse();

            new Thread(() -> {
                try {
                    Thread.sleep(1500);

                    Platform.runLater(() -> {
                        System.out.println("📢 Appel du callback pour afficher le podium");
                        a.getView().declareWinner();
                        classementView.setVisible(false);

                        if (onRaceFinished != null) {
                            System.out.println("🎯 Exécution du callback onRaceFinished");
                            onRaceFinished.run();
                        } else {
                            System.out.println("⚠️ Callback onRaceFinished est NULL !");
                        }
                    });
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }).start();
        }
    }

    public boolean isCourseTerminee() {
        return courseTerminee;
    }
}
