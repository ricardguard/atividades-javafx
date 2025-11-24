package com.java.javafx.activities;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

public class Activity4_SchoolAverage implements ActivityInterface {

    private final TextField nameField = new TextField();
    private final TextField note1Field = new TextField();
    private final TextField note2Field = new TextField();
    private final TextField note3Field = new TextField();
    private final Label resultLabel = new Label("Resultado: ");

    @Override
    public Parent getView() {
        VBox root = new VBox(10);
        root.setPadding(new Insets(10));
        root.setAlignment(Pos.TOP_CENTER);

        Label title = new Label("Atividade 4: Média Escolar");
        title.setStyle("-fx-font-weight: bold;");

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.setPadding(new Insets(10));

        nameField.setPromptText("Nome do Aluno");
        note1Field.setPromptText("Nota 1");
        note2Field.setPromptText("Nota 2");
        note3Field.setPromptText("Nota 3");

        form.add(new Label("Nome:"), 0, 0);
        form.add(nameField, 1, 0);
        form.add(new Label("Nota 1:"), 0, 1);
        form.add(note1Field, 1, 1);
        form.add(new Label("Nota 2:"), 0, 2);
        form.add(note2Field, 1, 2);
        form.add(new Label("Nota 3:"), 0, 3);
        form.add(note3Field, 1, 3);

        Button calculateButton = new Button("Calcular Média");
        calculateButton.setMaxWidth(Double.MAX_VALUE);
        calculateButton.setOnAction(e -> calculateAverage());

        root.getChildren().addAll(title, form, calculateButton, resultLabel);
        return root;
    }

    private void calculateAverage() {
        String name = nameField.getText().trim();
        String status;

        try {
            double n1 = Double.parseDouble(note1Field.getText());
            double n2 = Double.parseDouble(note2Field.getText());
            double n3 = Double.parseDouble(note3Field.getText());

            double average = (n1 + n2 + n3) / 3.0;

            if (average >= 7.0) {
                status = "Aprovado";
            } else if (average >= 4.0) {
                status = "Recuperação";
            } else {
                status = "Reprovado";
            }

            String result = String.format("Aluno %s — média: %.1f — %s.", name, average, status);
            resultLabel.setText("Resultado: " + result);

        } catch (NumberFormatException e) {
            resultLabel.setText("Resultado: Digite notas válidas.");
        }
    }
}
