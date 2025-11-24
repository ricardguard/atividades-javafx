package com.java.javafx.activities;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.List;

public class Activity6_SandwichBuilder implements ActivityInterface {

    private final TextField clientNameField = new TextField();
    private final ComboBox<String> breadComboBox = new ComboBox<>();
    private final ToggleGroup meatGroup = new ToggleGroup();
    private final CheckBox cheeseCheck = new CheckBox("Queijo");
    private final CheckBox baconCheck = new CheckBox("Bacon");
    private final CheckBox saladCheck = new CheckBox("Salada");
    private final CheckBox sauceCheck = new CheckBox("Molho");
    private final Label resultLabel = new Label("Resumo do Pedido: ");

    @Override
    public Parent getView() {
        VBox root = new VBox(10);
        root.setPadding(new Insets(10));
        root.setAlignment(Pos.TOP_CENTER);

        Label title = new Label("Atividade 6: Montagem de Lanche");
        title.setStyle("-fx-font-weight: bold;");

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.setPadding(new Insets(10));

        // Nome do Cliente
        clientNameField.setPromptText("Nome do Cliente");
        form.add(new Label("Nome do Cliente:"), 0, 0);
        form.add(clientNameField, 1, 0);

        // Tipo de Pão
        breadComboBox.getItems().addAll("Francês", "Integral", "Australiano");
        breadComboBox.setValue("Francês");
        form.add(new Label("Tipo de Pão:"), 0, 1);
        form.add(breadComboBox, 1, 1);

        // Tipo de Carne (RadioButton)
        RadioButton beefRadio = new RadioButton("Bovina");
        RadioButton chickenRadio = new RadioButton("Frango");
        RadioButton soyRadio = new RadioButton("Soja");
        beefRadio.setToggleGroup(meatGroup);
        chickenRadio.setToggleGroup(meatGroup);
        soyRadio.setToggleGroup(meatGroup);
        beefRadio.setSelected(true); // Seleção padrão

        HBox meatBox = new HBox(10, beefRadio, chickenRadio, soyRadio);
        form.add(new Label("Tipo de Carne:"), 0, 2);
        form.add(meatBox, 1, 2);

        // Adicionais (CheckBox)
        VBox extrasBox = new VBox(5, cheeseCheck, baconCheck, saladCheck, sauceCheck);
        form.add(new Label("Adicionais:"), 0, 3);
        form.add(extrasBox, 1, 3);

        Button generateButton = new Button("Gerar Pedido");
        generateButton.setMaxWidth(Double.MAX_VALUE);
        generateButton.setOnAction(e -> generateOrder());

        root.getChildren().addAll(title, form, generateButton, resultLabel);
        return root;
    }

    private void generateOrder() {
        String clientName = clientNameField.getText().trim();
        String bread = breadComboBox.getValue();
        String meat = ((RadioButton) meatGroup.getSelectedToggle()).getText();

        List<String> extras = new ArrayList<>();
        if (cheeseCheck.isSelected()) extras.add("queijo");
        if (baconCheck.isSelected()) extras.add("bacon");
        if (saladCheck.isSelected()) extras.add("salada");
        if (sauceCheck.isSelected()) extras.add("molho");

        String extrasText;
        if (extras.isEmpty()) {
            extrasText = "sem adicionais.";
        } else if (extras.size() == 1) {
            extrasText = "com " + extras.get(0) + ".";
        } else {
            // Ex: "com queijo, bacon e salada."
            String lastExtra = extras.remove(extras.size() - 1);
            extrasText = "com " + String.join(", ", extras) + " e " + lastExtra + ".";
        }

        String summary = String.format("Pedido de %s: pão %s com carne %s, %s",
                clientName.isEmpty() ? "Cliente" : clientName,
                bread.toLowerCase(),
                meat.toLowerCase(),
                extrasText);

        resultLabel.setText("Resumo do Pedido: " + summary);
    }
}
