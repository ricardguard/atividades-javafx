package com.java.javafx.activities;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class Activity1_Calculator implements ActivityInterface {

    private final TextField num1Field = new TextField();
    private final TextField num2Field = new TextField();
    private final Label resultLabel = new Label("Resultado: ");

    @Override
    public Parent getView() {
        VBox root = new VBox(10);
        root.setPadding(new Insets(10));
        root.setAlignment(Pos.TOP_CENTER);

        Label title = new Label("Atividade 1: Calculadora");
        title.setStyle("-fx-font-weight: bold;");

        num1Field.setPromptText("Primeiro número");
        num2Field.setPromptText("Segundo número");

        // Layout para os campos de entrada
        VBox inputLayout = new VBox(5, num1Field, num2Field);

        // Layout para os botões de operação
        HBox buttonLayout = new HBox(10);
        buttonLayout.setAlignment(Pos.CENTER);

        Button addButton = new Button("+");
        Button subButton = new Button("-");
        Button mulButton = new Button("×");
        Button divButton = new Button("÷");

        addButton.setOnAction(e -> calculate('+'));
        subButton.setOnAction(e -> calculate('-'));
        mulButton.setOnAction(e -> calculate('*'));
        divButton.setOnAction(e -> calculate('/'));

        buttonLayout.getChildren().addAll(addButton, subButton, mulButton, divButton);

        root.getChildren().addAll(title, inputLayout, buttonLayout, resultLabel);
        return root;
    }

    private void calculate(char operator) {
        try {
            double num1 = Double.parseDouble(num1Field.getText());
            double num2 = Double.parseDouble(num2Field.getText());
            double result = 0;

            switch (operator) {
                case '+':
                    result = num1 + num2;
                    break;
                case '-':
                    result = num1 - num2;
                    break;
                case '*':
                    result = num1 * num2;
                    break;
                case '/':
                    if (num2 == 0) {
                        resultLabel.setText("Resultado: Erro (Divisão por zero)");
                        return;
                    }
                    result = num1 / num2;
                    break;
            }

            resultLabel.setText(String.format("Resultado: %.2f", result));

        } catch (NumberFormatException e) {
            resultLabel.setText("Resultado: Digite números válidos.");
        }
    }
}
