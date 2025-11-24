package com.java.javafx.activities;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.Random;

public class Activity8_GuessingGame implements ActivityInterface {

    private final TextField guessField = new TextField();
    private final Label resultLabel = new Label("Tente adivinhar o número entre 1 e 10.");
    private int secretNumber;

    @Override
    public Parent getView() {
        VBox root = new VBox(10);
        root.setPadding(new Insets(10));
        root.setAlignment(Pos.TOP_CENTER);

        Label title = new Label("Atividade 8: Jogo de Adivinhação");
        title.setStyle("-fx-font-weight: bold;");

        guessField.setPromptText("Seu palpite (1-10)");
        guessField.setMaxWidth(150);

        Button checkButton = new Button("Verificar");
        Button newGameButton = new Button("Tentar novamente");

        checkButton.setOnAction(e -> checkGuess());
        newGameButton.setOnAction(e -> startNewGame());

        HBox buttonBox = new HBox(10, checkButton, newGameButton);
        buttonBox.setAlignment(Pos.CENTER);

        startNewGame(); // Inicia o jogo ao carregar

        root.getChildren().addAll(title, guessField, buttonBox, resultLabel);
        return root;
    }

    private void startNewGame() {
        Random random = new Random();
        // Sorteia um número de 1 a 10
        secretNumber = random.nextInt(10) + 1;
        resultLabel.setText("Tente adivinhar o número entre 1 e 10.");
        guessField.clear();
        guessField.setDisable(false);
    }

    private void checkGuess() {
        try {
            int guess = Integer.parseInt(guessField.getText());

            if (guess < 1 || guess > 10) {
                resultLabel.setText("Digite um número válido (entre 1 e 10).");
                return;
            }

            if (guess == secretNumber) {
                resultLabel.setText("Acertou! O número era " + secretNumber + ".");
                guessField.setDisable(true);
            } else {
                resultLabel.setText("Errou! O número era " + secretNumber + ".");
                guessField.setDisable(true);
            }

        } catch (NumberFormatException e) {
            resultLabel.setText("Digite um número válido.");
        }
    }
}
