package com.java.javafx.activities;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

import java.util.HashMap;
import java.util.Map;

public class Activity9_EnergyBillSimulator implements ActivityInterface {

    private final TextField clientNameField = new TextField();
    private final TextField kwhField = new TextField();
    private final ComboBox<String> typeComboBox = new ComboBox<>();
    private final Label resultLabel = new Label("Resultado: ");

    // Tarifas por tipo de residência (R$ por kWh)
    private static final Map<String, Double> TARIFFS = new HashMap<>();
    static {
        TARIFFS.put("Residencial", 0.60);
        TARIFFS.put("Comercial", 0.48);
        TARIFFS.put("Industrial", 0.75);
    }

    @Override
    public Parent getView() {
        VBox root = new VBox(10);
        root.setPadding(new Insets(10));
        root.setAlignment(Pos.TOP_CENTER);

        Label title = new Label("Atividade 9: Simulador de Conta de Luz");
        title.setStyle("-fx-font-weight: bold;");

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.setPadding(new Insets(10));

        clientNameField.setPromptText("Nome do Cliente");
        kwhField.setPromptText("Quantidade de kWh consumidos");
        typeComboBox.getItems().addAll(TARIFFS.keySet());
        typeComboBox.setValue("Residencial");

        form.add(new Label("Nome do Cliente:"), 0, 0);
        form.add(clientNameField, 1, 0);
        form.add(new Label("Consumo (kWh):"), 0, 1);
        form.add(kwhField, 1, 1);
        form.add(new Label("Tipo de Residência:"), 0, 2);
        form.add(typeComboBox, 1, 2);

        Button calculateButton = new Button("Calcular");
        calculateButton.setMaxWidth(Double.MAX_VALUE);
        calculateButton.setOnAction(e -> calculateBill());

        root.getChildren().addAll(title, form, calculateButton, resultLabel);
        return root;
    }

    private void calculateBill() {
        String clientName = clientNameField.getText().trim();
        String type = typeComboBox.getValue();

        if (clientName.isEmpty()) {
            clientName = "Cliente Não Informado";
        }

        try {
            double kwh = Double.parseDouble(kwhField.getText());
            Double tariff = TARIFFS.get(type);

            if (tariff == null) {
                resultLabel.setText("Resultado: Erro - Tipo de residência inválido.");
                return;
            }

            double totalValue = kwh * tariff;

            String result = String.format("Cliente: %s — Tipo: %s — Consumo: %.0f kWh — Valor: R$%.2f",
                    clientName, type, kwh, totalValue);

            resultLabel.setText("Resultado: " + result);

        } catch (NumberFormatException e) {
            resultLabel.setText("Resultado: Digite um valor de consumo (kWh) válido.");
        }
    }
}
