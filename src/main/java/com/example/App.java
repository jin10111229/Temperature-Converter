package com.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) {
        // 標題
        Label titleLabel = new Label("溫度轉換器");
        titleLabel.getStyleClass().add("title-label");

        // 輸入框
        TextField inputField = new TextField();
        inputField.setPromptText("請輸入溫度數值...");
        inputField.getStyleClass().add("input-field");

        // 單位選擇下拉選單
        ComboBox<String> fromUnit = new ComboBox<>();
        fromUnit.getItems().addAll("攝氏 (°C)", "華氏 (°F)", "克氏 (K)");
        fromUnit.setValue("攝氏 (°C)");

        Label arrowLabel = new Label("➔");
        arrowLabel.getStyleClass().add("arrow-label");

        ComboBox<String> toUnit = new ComboBox<>();
        toUnit.getItems().addAll("攝氏 (°C)", "華氏 (°F)", "克氏 (K)");
        toUnit.setValue("華氏 (°F)");

        HBox unitBox = new HBox(10, fromUnit, arrowLabel, toUnit);
        unitBox.setAlignment(Pos.CENTER);

        // 轉換與清除按鈕
        Button convertBtn = new Button("立即轉換");
        convertBtn.getStyleClass().add("convert-btn");

        Button clearBtn = new Button("清除");
        clearBtn.getStyleClass().add("clear-btn");

        HBox buttonBox = new HBox(12, convertBtn, clearBtn);
        buttonBox.setAlignment(Pos.CENTER);

        // 結果顯示區
        Label resultLabel = new Label("結果將顯示於此");
        resultLabel.getStyleClass().add("result-label");

        // 轉換按鈕事件
        convertBtn.setOnAction(e -> {
            String inputText = inputField.getText().trim();
            if (inputText.isEmpty()) {
                showError(resultLabel, "請先輸入數值！");
                return;
            }
            try {
                double inputValue = Double.parseDouble(inputText);
                double convertedValue = convertTemperature(inputValue, fromUnit.getValue(), toUnit.getValue());
                resultLabel.getStyleClass().remove("error-label");
                resultLabel.setText(String.format("%.2f %s", convertedValue, getUnitSymbol(toUnit.getValue())));
            } catch (NumberFormatException ex) {
                showError(resultLabel, "格式錯誤：請輸入有效的數字！");
            }
        });

        // 清除按鈕事件
        clearBtn.setOnAction(e -> {
            inputField.clear();
            resultLabel.getStyleClass().remove("error-label");
            resultLabel.setText("結果將顯示於此");
        });

        // 主版面配置
        VBox root = new VBox(18, titleLabel, inputField, unitBox, buttonBox, resultLabel);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));
        root.getStyleClass().add("root-pane");

        Scene scene = new Scene(root, 380, 340);
        // 載入 CSS 樣式表
        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());

        stage.setTitle("Temperature Converter");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    private double convertTemperature(double value, String from, String to) {
        if (from.equals(to)) return value;

        // 先統一轉成攝氏 (°C)
        double celsius;
        if (from.contains("華氏")) {
            celsius = (value - 32) * 5.0 / 9.0;
        } else if (from.contains("克氏")) {
            celsius = value - 273.15;
        } else {
            celsius = value;
        }

        // 再從攝氏轉成目標單位
        if (to.contains("華氏")) {
            return (celsius * 9.0 / 5.0) + 32;
        } else if (to.contains("克氏")) {
            return celsius + 273.15;
        } else {
            return celsius;
        }
    }

    private String getUnitSymbol(String unit) {
        if (unit.contains("攝氏")) return "°C";
        if (unit.contains("華氏")) return "°F";
        return "K";
    }

    private void showError(Label label, String message) {
        if (!label.getStyleClass().contains("error-label")) {
            label.getStyleClass().add("error-label");
        }
        label.setText(message);
    }

    public static void main(String[] args) {
        launch();
    }
}