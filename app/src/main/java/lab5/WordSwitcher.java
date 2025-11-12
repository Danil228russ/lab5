package lab5;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;

public class WordSwitcher {
    private boolean isFirstToSecond = true;
    private TextField field1;
    private TextField field2;
    private Button switchButton;

    public WordSwitcher() {
        initializeComponents();
    }

    private void initializeComponents() {
        field1 = new TextField();
        field2 = new TextField();
        switchButton = new Button();
        updateSwitchButton();
        
        switchButton.setOnAction(e -> switchText());
    }

    private void switchText() {
        if (isFirstToSecond) {
            field2.setText(field1.getText());
            field1.clear();
        } else {
            field1.setText(field2.getText());
            field2.clear();
        }
        isFirstToSecond = !isFirstToSecond;
        updateSwitchButton();
    }

    private void updateSwitchButton() {
        Polygon arrow = new Polygon();
        if (isFirstToSecond) {
            arrow.getPoints().addAll(0.0, 10.0, 20.0, 0.0, 20.0, 20.0);
        } else {
            arrow.getPoints().addAll(20.0, 10.0, 0.0, 0.0, 0.0, 20.0);
        }
        arrow.setFill(Color.BLACK);
        switchButton.setGraphic(arrow);
    }

    public VBox createContent() {
        VBox layout = new VBox(10);
        layout.setPadding(new Insets(10));
        layout.getChildren().addAll(field1, switchButton, field2);
        return layout;
    }
}