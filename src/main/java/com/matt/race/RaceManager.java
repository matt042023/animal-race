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

    public RaceManager(VBox root, ClassementView classementView) {
        this.root = root;
        this.classementView = classementView;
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

        // Générer les obstacles
        obstacleManager.genererObstacles();

        System.out.println("\n🏁 === DÉPART DE LA COURSE === 🏁\n");

        for (Animal a : animaux) {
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

            if (arbitre != null) arbitre.arreterCourse();

            new Thread(() -> {
                try {
                    Thread.sleep(1500);

                    List<Animal> nonFinis = new ArrayList<>(tousLesAnimaux);
                    nonFinis.removeAll(animauxFinis);
                    nonFinis.sort(Comparator.comparingInt(Animal::getPosition).reversed());
                    animauxFinis.addAll(nonFinis);

                    Platform.runLater(() -> {
                        a.getView().declareWinner();
                        classementView.setVisible(false);

                        Animal premier = animauxFinis.get(0);
                        Animal deuxieme = animauxFinis.size() > 1 ? animauxFinis.get(1) : premier;
                        Animal troisieme = animauxFinis.size() > 2 ? animauxFinis.get(2) : deuxieme;

                        PodiumView podium = new PodiumView(premier, deuxieme, troisieme, () -> {
                            if (onRaceFinished != null) onRaceFinished.run();
                        });

                        root.getChildren().add(podium);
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
