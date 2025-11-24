package com.java.javafx.activities;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class Activity5_TableRegistration implements ActivityInterface {

    private final TextField nameField = new TextField();
    private final TextField ageField = new TextField();
    private final ComboBox<String> courseComboBox = new ComboBox<>();
    private final TableView<Student> tableView = new TableView<>();
    private final ObservableList<Student> studentList = FXCollections.observableArrayList();
    private final Label messageLabel = new Label();

    @Override
    public Parent getView() {
        VBox root = new VBox(10);
        root.setPadding(new Insets(10));
        root.setAlignment(Pos.TOP_CENTER);

        Label title = new Label("Atividade 5: Cadastro de Alunos (Tabela)");
        title.setStyle("-fx-font-weight: bold;");

        // --- Formulário de Cadastro ---
        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.setPadding(new Insets(10));

        nameField.setPromptText("Nome");
        ageField.setPromptText("Idade");
        courseComboBox.getItems().addAll("Engenharia", "Medicina", "Direito", "Computação");
        courseComboBox.setValue("Computação");

        form.add(new Label("Nome:"), 0, 0);
        form.add(nameField, 1, 0);
        form.add(new Label("Idade:"), 0, 1);
        form.add(ageField, 1, 1);
        form.add(new Label("Curso:"), 0, 2);
        form.add(courseComboBox, 1, 2);

        // --- Botões ---
        Button addButton = new Button("Adicionar");
        Button deleteButton = new Button("Excluir");
        addButton.setOnAction(e -> addStudent());
        deleteButton.setOnAction(e -> deleteStudent());

        HBox buttonBox = new HBox(10, addButton, deleteButton);
        buttonBox.setAlignment(Pos.CENTER);

        // --- Tabela ---
        TableColumn<Student, String> nameCol = new TableColumn<>("Nome");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameCol.setPrefWidth(150);

        TableColumn<Student, Integer> ageCol = new TableColumn<>("Idade");
        ageCol.setCellValueFactory(new PropertyValueFactory<>("age"));
        ageCol.setPrefWidth(80);

        TableColumn<Student, String> courseCol = new TableColumn<>("Curso");
        courseCol.setCellValueFactory(new PropertyValueFactory<>("course"));
        courseCol.setPrefWidth(150);

        tableView.getColumns().addAll(nameCol, ageCol, courseCol);
        tableView.setItems(studentList);
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        root.getChildren().addAll(title, form, buttonBox, messageLabel, tableView);
        return root;
    }

    private void addStudent() {
        String name = nameField.getText().trim();
        String ageText = ageField.getText().trim();
        String course = courseComboBox.getValue();

        if (name.isEmpty() || ageText.isEmpty() || course == null) {
            messageLabel.setText("Preencha todos os campos.");
            return;
        }

        try {
            int age = Integer.parseInt(ageText);
            if (age <= 0) {
                messageLabel.setText("Idade deve ser um número positivo.");
                return;
            }

            Student newStudent = new Student(name, age, course);
            studentList.add(newStudent);
            messageLabel.setText("Aluno " + name + " adicionado com sucesso!");

            // Limpar campos
            nameField.clear();
            ageField.clear();

        } catch (NumberFormatException e) {
            messageLabel.setText("Idade deve ser um número válido.");
        }
    }

    private void deleteStudent() {
        Student selectedStudent = tableView.getSelectionModel().getSelectedItem();
        if (selectedStudent != null) {
            studentList.remove(selectedStudent);
            messageLabel.setText("Aluno " + selectedStudent.getName() + " excluído.");
        } else {
            messageLabel.setText("Selecione um aluno para excluir.");
        }
    }
}
