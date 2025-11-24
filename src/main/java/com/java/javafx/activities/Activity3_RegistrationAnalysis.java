package com.java.javafx.activities;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

public class Activity3_RegistrationAnalysis implements ActivityInterface {

    private final TextField nameField = new TextField();
    private final TextField ageField = new TextField();
    private final ComboBox<String> genderComboBox = new ComboBox<>();
    private final CheckBox sportsCheckBox = new CheckBox("Gosta de praticar esportes");
    private final Label resultLabel = new Label("Resumo: ");
    private final Label observationLabel = new Label("Observação: ");

    @Override
    public Parent getView() {
        VBox root = new VBox(10);
        root.setPadding(new Insets(10));
        root.setAlignment(Pos.TOP_CENTER);

        Label title = new Label("Atividade 3: Cadastro de Pessoa + Análise");
        title.setStyle("-fx-font-weight: bold;");

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.setPadding(new Insets(10));

        // Configuração dos campos
        nameField.setPromptText("Nome");
        ageField.setPromptText("Idade");
        genderComboBox.getItems().addAll("Masculino", "Feminino", "Outro");
        genderComboBox.setValue("Masculino");

        // Adicionando ao GridPane
        form.add(new Label("Nome:"), 0, 0);
        form.add(nameField, 1, 0);
        form.add(new Label("Idade:"), 0, 1);
        form.add(ageField, 1, 1);
        form.add(new Label("Sexo:"), 0, 2);
        form.add(genderComboBox, 1, 2);
        form.add(sportsCheckBox, 0, 3, 2, 1); // Span 2 colunas

        Button analyzeButton = new Button("Analisar");
        analyzeButton.setMaxWidth(Double.MAX_VALUE);
        analyzeButton.setOnAction(e -> analyzeData());

        root.getChildren().addAll(title, form, analyzeButton, resultLabel, observationLabel);
        return root;
    }

    private void analyzeData() {
        String name = nameField.getText().trim();
        String ageText = ageField.getText().trim();
        String gender = genderComboBox.getValue();
        boolean likesSports = sportsCheckBox.isSelected();

        if (name.isEmpty() || ageText.isEmpty()) {
            resultLabel.setText("Resumo: Preencha todos os campos.");
            observationLabel.setText("Observação: ");
            return;
        }

        try {
            int age = Integer.parseInt(ageText);

            // 1. Resumo
            String sportsStatus = likesSports ? "gosta de esportes." : "não gosta de esportes.";
            String summary = String.format("%s, %d anos, do sexo %s, %s",
                    name, age, gender.toLowerCase(), sportsStatus);
            resultLabel.setText("Resumo: " + summary);

            // 2. Observação
            String observation;
            if (age < 18) {
                observation = "Menor de idade.";
            } else {
                observation = "Maior de idade.";
            }
            observationLabel.setText("Observação: " + observation);

        } catch (NumberFormatException e) {
            resultLabel.setText("Resumo: A idade deve ser um número válido.");
            observationLabel.setText("Observação: ");
        }
    }
}
