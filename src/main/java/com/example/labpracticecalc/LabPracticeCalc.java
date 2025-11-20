package com.example.labpracticecalc;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.io.IOException;

public class LabPracticeCalc extends Application {
    @Override
    public void start(Stage primaryStage) {
        // Input fields
        TextField number1Field = new TextField();
        TextField number2Field = new TextField();

        // Labels
        Label number1Label = new Label("Number 1:");
        Label number2Label = new Label("Number 2:");
        Label resultLabel = new Label("Result:");

        // Output field (non-editable)
        TextField resultField = new TextField();
        resultField.setEditable(false);

        // Buttons
        Button addButton = new Button("+");
        Button subtractButton = new Button("-");
        Button multiplyButton = new Button("*");
        Button divideButton = new Button("/");

        // Layout
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10));
        grid.setHgap(10);
        grid.setVgap(10);

        // Positioning
        grid.add(number1Label, 0, 0, 1,1);
        grid.add(number1Field, 1, 0, 4,1);
        grid.add(number2Label, 0, 1, 1,1);
        grid.add(number2Field, 1, 1, 4, 1);

        grid.add(addButton, 1, 2, 1, 1);
        grid.add(subtractButton, 2, 2, 1, 1);
        grid.add(multiplyButton, 3, 2, 1, 1);
        grid.add(divideButton, 4, 2, 1, 1);

        grid.add(resultLabel, 0, 3, 1, 1);
        grid.add(resultField, 1, 3, 4, 1);

        // Event Handling with lambdas
        addButton.setOnAction(e -> calculate(number1Field, number2Field, resultField, "+"));
        subtractButton.setOnAction(e -> calculate(number1Field, number2Field, resultField, "-"));
        multiplyButton.setOnAction(e -> calculate(number1Field, number2Field, resultField, "*"));
        divideButton.setOnAction(e -> calculate(number1Field, number2Field, resultField, "/"));

        // Scene setup
        Scene scene = new Scene(grid, 300, 200);
        primaryStage.setTitle("Simple JavaFX Calculator");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void calculate(TextField num1, TextField num2, TextField result, String op) {
        try {
            double n1 = Double.parseDouble(num1.getText());
            double n2 = Double.parseDouble(num2.getText());
            double res = 0;

            switch (op) {
                case "+": res = n1 + n2; break;
                case "-": res = n1 - n2; break;
                case "*": res = n1 * n2; break;
                case "/":
                    if (n2 == 0) {
                        result.setText("Error: Divide by zero");
                        return;
                    }
                    res = n1 / n2;
                    break;
            }
            result.setText(String.valueOf(res));
        } catch (NumberFormatException ex) {
            result.setText("Error: Invalid input");
        }
    }

}
