package com.tsuneyo.scical.controller;

import com.tsuneyo.scical.service.CalculationService;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class MainController {
    @FXML
    private Label expressionLabel;

    @FXML
    private Label resultLabel;

    private final CalculationService calculationService = new CalculationService();
    private String expression = "";
    private boolean resultShown;

    @FXML
    private void initialize() {
        resultLabel.setText("0");
    }

    @FXML
    private void handleButton(javafx.event.ActionEvent event) {
        Button button = (Button) event.getSource();
        String value = button.getText();

        switch (value) {
            case "AC" -> clear();
            case "DEL" -> deleteLast();
            case "=" -> calculate();
            case "×" -> append("*");
            case "÷" -> append("/");
            case "π" -> append("pi");
            case "e" -> append("e");
            case "sin", "cos", "tan", "sqrt", "ln", "log" -> append(value + "(");
            case "x²" -> append("^2");
            case "xʸ" -> append("^");
            case "√" -> append("sqrt(");
            case "Ans" -> append(resultLabel.getText());
            default -> append(value);
        }
    }

    private void append(String value) {
        if (resultShown && startsNewExpression(value)) {
            expression = "";
        }

        expression += value;
        resultShown = false;
        updateDisplay();
    }

    private boolean startsNewExpression(String value) {
        return value.matches("[0-9.]") || value.equals("pi") || value.equals("e")
                || value.endsWith("(") || value.equals("sqrt(");
    }

    private void clear() {
        expression = "";
        resultShown = false;
        expressionLabel.setText("");
        resultLabel.setText("0");
    }

    private void deleteLast() {
        if (expression.isEmpty()) {
            return;
        }

        if (expression.endsWith("sqrt(")) {
            expression = expression.substring(0, expression.length() - 5);
        } else if (expression.endsWith("sin(") || expression.endsWith("cos(")
                || expression.endsWith("tan(") || expression.endsWith("log(")
                || expression.endsWith("ln(")) {
            expression = expression.substring(0, expression.length() - 4);
        } else if (expression.endsWith("pi")) {
            expression = expression.substring(0, expression.length() - 2);
        } else {
            expression = expression.substring(0, expression.length() - 1);
        }

        updateDisplay();
    }

    private void calculate() {
        if (expression.isBlank()) {
            return;
        }

        try {
            double result = calculationService.calculate(expression);
            expressionLabel.setText(expression + " =");
            resultLabel.setText(formatResult(result));
            expression = formatResult(result);
            resultShown = true;
        } catch (IllegalArgumentException | ArithmeticException exception) {
            resultLabel.setText("Error");
            expressionLabel.setText(exception.getMessage());
            resultShown = true;
        }
    }

    private String formatResult(double value) {
        if (!Double.isFinite(value)) {
            return "Error";
        }

        if (value == Math.rint(value) && Math.abs(value) < 1.0e15) {
            return String.format("%.0f", value);
        }

        return String.format("%.10g", value);
    }

    private void updateDisplay() {
        expressionLabel.setText(expression);
        resultLabel.setText(expression.isEmpty() ? "0" : "");
    }
}
