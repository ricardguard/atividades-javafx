package com.java.javafx.activities;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.util.Duration;

public class Activity7_TrafficLightSimulator implements ActivityInterface {

    private final Circle redLight = new Circle(30, Color.GRAY);
    private final Circle yellowLight = new Circle(30, Color.GRAY);
    private final Circle greenLight = new Circle(30, Color.GRAY);
    private final Timeline timeline = new Timeline();
    private int currentState = 0; // 0: Vermelho, 1: Amarelo, 2: Verde

    @Override
    public Parent getView() {
        VBox root = new VBox(10);
        root.setPadding(new Insets(10));
        root.setAlignment(Pos.TOP_CENTER);

        VBox trafficLight = new VBox(10, redLight, yellowLight, greenLight);
        trafficLight.setStyle("-fx-background-color: black; -fx-padding: 10; -fx-border-radius: 10; -fx-background-radius: 10;");
        trafficLight.setAlignment(Pos.CENTER);

        Button startButton = new Button("Iniciar");
        Button stopButton = new Button("Parar");

        startButton.setOnAction(e -> startSimulation());
        stopButton.setOnAction(e -> stopSimulation());

        HBox buttonBox = new HBox(10, startButton, stopButton);
        buttonBox.setAlignment(Pos.CENTER);

        // Configuração inicial
        redLight.setFill(Color.RED);
        currentState = 0;

        // Configuração do Timeline
        timeline.getKeyFrames().add(new KeyFrame(Duration.seconds(2), e -> changeLight()));
        timeline.setCycleCount(Timeline.INDEFINITE);

        root.getChildren().addAll(trafficLight, buttonBox);
        return root;
    }

    private void changeLight() {
        // Apaga todas as luzes
        redLight.setFill(Color.GRAY);
        yellowLight.setFill(Color.GRAY);
        greenLight.setFill(Color.GRAY);

        currentState = (currentState + 1) % 3;

        switch (currentState) {
            case 0: // Vermelho
                redLight.setFill(Color.RED);
                break;
            case 1: // Amarelo
                yellowLight.setFill(Color.YELLOW);
                break;
            case 2: // Verde
                greenLight.setFill(Color.GREEN);
                break;
        }
    }

    private void startSimulation() {
        timeline.play();
    }

    private void stopSimulation() {
        timeline.stop();
        // Reset para o estado inicial (Vermelho)
        redLight.setFill(Color.RED);
        yellowLight.setFill(Color.GRAY);
        greenLight.setFill(Color.GRAY);
        currentState = 0;
    }
}
