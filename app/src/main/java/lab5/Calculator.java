package lab5;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

public class Calculator {
    private TextField display;
    private double firstOperand;
    private String pendingOperation;
    private boolean startNewNumber;

    public Calculator() {
        initializeComponents();
    }

    private void initializeComponents() {
        display = new TextField("0");
        display.setEditable(false);
        display.setStyle("-fx-font-size: 18; -fx-alignment: center-right;");
        startNewNumber = true;
        pendingOperation = "";
    }

    private void handleNumber(String number) {
        if (startNewNumber) {
            display.setText(number);
            startNewNumber = false;
        } else {
            display.setText(display.getText() + number);
        }
    }

    private void handleOperation(String operation) {
        if (!pendingOperation.isEmpty()) {
            calculateResult();
        }
        
        firstOperand = Double.parseDouble(display.getText());
        pendingOperation = operation;
        startNewNumber = true;
    }

    private void calculateResult() {
        if (pendingOperation.isEmpty()) return;
        
        double secondOperand = Double.parseDouble(display.getText());
        double result = 0;
        
        switch (pendingOperation) {
            case "+":
                result = firstOperand + secondOperand;
                break;
            case "-":
                result = firstOperand - secondOperand;
                break;
            case "×":
                result = firstOperand * secondOperand;
                break;
            case "/":
                if (secondOperand == 0) {
                    display.setText("Ошибка: деление на 0");
                    pendingOperation = "";
                    startNewNumber = true;
                    return;
                }
                result = firstOperand / secondOperand;
                break;
        }
        
        display.setText(formatResult(result));
        pendingOperation = "";
        startNewNumber = true;
    }

    private String formatResult(double result) {
        if (result == (long) result) {
            return String.format("%d", (long) result);
        } else {
            return String.format("%s", result);
        }
    }

    private void clear() {
        display.setText("0");
        firstOperand = 0;
        pendingOperation = "";
        startNewNumber = true;
    }

    public VBox createContent() {
        GridPane buttonGrid = new GridPane();
        buttonGrid.setHgap(5);
        buttonGrid.setVgap(5);
        buttonGrid.setPadding(new Insets(10));

        String[][] buttonLabels = {
            {"7", "8", "9", "/"},
            {"4", "5", "6", "×"},
            {"1", "2", "3", "-"},
            {"0", "C", "=", "+"}
        };

        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 4; col++) {
                Button button = new Button(buttonLabels[row][col]);
                button.setPrefSize(60, 40);
                button.setStyle("-fx-font-size: 14;");
                
                String label = buttonLabels[row][col];
                
                if (label.matches("[0-9]")) {
                    button.setOnAction(e -> handleNumber(label));
                } else if (label.matches("[+\\-×/]")) {
                    button.setOnAction(e -> handleOperation(label));
                } else if (label.equals("=")) {
                    button.setOnAction(e -> calculateResult());
                } else if (label.equals("C")) {
                    button.setOnAction(e -> clear());
                }
                
                buttonGrid.add(button, col, row);
            }
        }

        VBox layout = new VBox(10, display, buttonGrid);
        layout.setPadding(new Insets(10));
        return layout;
    }
}