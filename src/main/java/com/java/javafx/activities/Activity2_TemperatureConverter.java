package com.java.javafx.activities;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class Activity2_TemperatureConverter implements ActivityInterface {

    private final TextField tempField = new TextField();
    private final Label resultLabel = new Label("Resultado: ");

    @Override
    public Parent getView() {
        VBox root = new VBox(10);
        root.setPadding(new Insets(10));
        root.setAlignment(Pos.TOP_CENTER);

        Label title = new Label("Atividade 2: Conversor de Temperatura");
        title.setStyle("-fx-font-weight: bold;");

        tempField.setPromptText("Temperatura a ser convertida");

        HBox buttonLayout = new HBox(10);
        buttonLayout.setAlignment(Pos.CENTER);

        Button toFahrenheitButton = new Button("Converter para °F");
        Button toCelsiusButton = new Button("Converter para °C");

        toFahrenheitButton.setOnAction(e -> convertToFahrenheit());
        toCelsiusButton.setOnAction(e -> convertToCelsius());

        buttonLayout.getChildren().addAll(toFahrenheitButton, toCelsiusButton);

        root.getChildren().addAll(title, tempField, buttonLayout, resultLabel);
        return root;
    }

    private void convertToFahrenheit() {
        try {
            double celsius = Double.parseDouble(tempField.getText());
            // Fórmula: F = C * 9/5 + 32
            double fahrenheit = celsius * 9.0 / 5.0 + 32.0;
            resultLabel.setText(String.format("Resultado: %.1f°F", fahrenheit));
        } catch (NumberFormatException e) {
            resultLabel.setText("Resultado: Digite um número válido.");
        }
    }

    private void convertToCelsius() {
        try {
            double fahrenheit = Double.parseDouble(tempField.getText());
            // Fórmula: C = (F - 32) * 5/9
            double celsius = (fahrenheit - 32.0) * 5.0 / 9.0;
            resultLabel.setText(String.format("Resultado: %.1f°C", celsius));
        } catch (NumberFormatException e) {
            resultLabel.setText("Resultado: Digite um número válido.");
        }
    }
}
