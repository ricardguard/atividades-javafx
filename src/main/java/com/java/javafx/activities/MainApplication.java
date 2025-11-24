package com.java.javafx.activities;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.Arrays;
import java.util.List;

public class MainApplication extends Application {

    private static final String APP_TITLE = "JavaFX - 9 Atividades";
    private static final int WINDOW_WIDTH = 400;
    private static final int WINDOW_HEIGHT = 600;

    @Override
    public void start(Stage stage) {
        stage.setTitle(APP_TITLE);

        // Lista de nomes das atividades para os botões
        List<String> activityNames = Arrays.asList(
                "Atividade 1: Calculadora",
                "Atividade 2: Conversor de Temperatura",
                "Atividade 3: Cadastro + Análise",
                "Atividade 4: Média Escolar",
                "Atividade 5: Cadastro Simples (Tabela)",
                "Atividade 6: Montagem de Lanche",
                "Atividade 7: Simulador de Semáforo",
                "Atividade 8: Jogo de Adivinhação",
                "Atividade 9: Simulador de Conta de Luz"
        );

        VBox root = new VBox(10);
        root.setStyle("-fx-padding: 20; -fx-alignment: center;");

        Label titleLabel = new Label("Selecione a Atividade:");
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-padding: 0 0 10 0;");
        root.getChildren().add(titleLabel);

        for (int i = 0; i < activityNames.size(); i++) {
            int activityNumber = i + 1;
            Button btn = new Button(activityNames.get(i));
            btn.setMaxWidth(Double.MAX_VALUE);
            btn.setOnAction(e -> openActivity(activityNumber, stage));
            root.getChildren().add(btn);
        }

        Scene scene = new Scene(root, WINDOW_WIDTH, WINDOW_HEIGHT);
        stage.setScene(scene);
        stage.show();
    }

    private void openActivity(int activityNumber, Stage primaryStage) {
        Stage activityStage = new Stage();
        activityStage.setTitle("Atividade " + activityNumber);

        VBox activityRoot = new VBox(10);
        activityRoot.setStyle("-fx-padding: 20;");

        // Adiciona um botão de voltar para a tela principal
        Button backButton = new Button("<- Voltar");
        backButton.setOnAction(e -> {
            activityStage.close();
            primaryStage.show();
        });
        activityRoot.getChildren().add(backButton);

        // O conteúdo de cada atividade será implementado em classes separadas
        switch (activityNumber) {
            case 1:
                activityRoot.getChildren().add(new Activity1_Calculator().getView());
                break;
            case 2:
                activityRoot.getChildren().add(new Activity2_TemperatureConverter().getView());
                break;
            case 3:
                activityRoot.getChildren().add(new Activity3_RegistrationAnalysis().getView());
                break;
            case 4:
                activityRoot.getChildren().add(new Activity4_SchoolAverage().getView());
                break;
            case 5:
                activityRoot.getChildren().add(new Activity5_TableRegistration().getView());
                break;
            case 6:
                activityRoot.getChildren().add(new Activity6_SandwichBuilder().getView());
                break;
            case 7:
                activityRoot.getChildren().add(new Activity7_TrafficLightSimulator().getView());
                break;
            case 8:
                activityRoot.getChildren().add(new Activity8_GuessingGame().getView());
                break;
            case 9:
                activityRoot.getChildren().add(new Activity9_EnergyBillSimulator().getView());
                break;
            default:
                activityRoot.getChildren().add(new Label("Atividade não implementada."));
                break;
        }

        Scene scene = new Scene(activityRoot, 500, 400);
        activityStage.setScene(scene);
        primaryStage.hide(); // Esconde a tela principal
        activityStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
