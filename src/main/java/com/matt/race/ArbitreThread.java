package com.matt.race;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ArbitreThread extends Thread {

    private final List<Animal> animaux;
    private final ClassementView classementView;
    private volatile boolean courseTerminee = false;

    public ArbitreThread(List<Animal> animaux, ClassementView classementView) {
        this.animaux = animaux;
        this.classementView = classementView;
        setDaemon(true);
    }

    @Override
    public void run() {
        try {
            while (!courseTerminee) {
                if (!courseTerminee) {
                    List<Animal> classement = animaux.stream()
                            .sorted(Comparator.comparingInt(Animal::getPosition).reversed())
                            .collect(Collectors.toList());

                    javafx.application.Platform.runLater(() -> {
                        if (!courseTerminee) {
                            classementView.update(classement);
                        }
                    });
                }
                Thread.sleep(1500);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void arreterCourse() {
        this.courseTerminee = true;
        this.interrupt();
    }
}
