package com.security.sensors;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class MainApp extends Application {
    private final SensorDataValidator validator = new SensorDataValidator();

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Система валідації сенсорних даних (White-Box Testing)");

        VBox root = new VBox(15);
        root.setPadding(new Insets(30));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #1a202c;");

        Label titleLabel = new Label("Аналізатор Телеметрії");
        titleLabel.setFont(Font.font("System", FontWeight.BOLD, 28));
        titleLabel.setTextFill(Color.web("#47E5BC"));

        Label descLabel = new Label("Введіть дані з датчиків через кому (0-1023):");
        descLabel.setFont(Font.font("System", 16));
        descLabel.setTextFill(Color.web("#A0AEC0"));

        TextField inputField = new TextField();
        inputField.setPromptText("Наприклад: 512, 1023, 0");
        inputField.setStyle("-fx-background-color: #2d3748; -fx-text-fill: #e2e8f0; -fx-font-size: 16px; -fx-padding: 10px;");
        inputField.setMaxWidth(400);

        Button validateBtn = new Button("Запустити валідацію");
        validateBtn.setStyle("-fx-background-color: #47E5BC; -fx-text-fill: #1a202c; -fx-font-weight: bold; -fx-font-size: 16px; -fx-padding: 10px 20px; -fx-cursor: hand;");

        Label resultLabel = new Label("Очікування даних...");
        resultLabel.setFont(Font.font("System", FontWeight.BOLD, 18));
        resultLabel.setTextFill(Color.web("#718096"));

        validateBtn.setOnAction(e -> {
            try {
                String text = inputField.getText();
                if (text == null || text.trim().isEmpty()) {
                    validator.validateAndAverage(new int[]{});
                }
                String[] parts = text.split(",");
                int[] data = new int[parts.length];
                for (int i = 0; i < parts.length; i++) {
                    data[i] = Integer.parseInt(parts[i].trim());
                }
                
                double result = validator.validateAndAverage(data);
                if (result == -1.0) {
                    resultLabel.setText("❌ ПОМИЛКА: Виявлено аномальні дані (поза межами 0-1023)!");
                    resultLabel.setTextFill(Color.web("#FC8181"));
                } else {
                    resultLabel.setText(String.format("✅ УСПІХ: Середнє значення = %.2f", result));
                    resultLabel.setTextFill(Color.web("#68D391"));
                }
            } catch (IllegalArgumentException ex) {
                resultLabel.setText("⚠️ КРИТИЧНИЙ ЗБІЙ: Порожній масив даних!");
                resultLabel.setTextFill(Color.web("#F6AD55"));
            } catch (Exception ex) {
                resultLabel.setText("❌ НЕВІРНИЙ ФОРМАТ: Введіть цілі числа через кому!");
                resultLabel.setTextFill(Color.web("#FC8181"));
            }
        });

        root.getChildren().addAll(titleLabel, descLabel, inputField, validateBtn, resultLabel);
        Scene scene = new Scene(root, 650, 400);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
