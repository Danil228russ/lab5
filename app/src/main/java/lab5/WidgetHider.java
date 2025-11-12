package lab5;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;
import java.util.HashMap;
import java.util.Map;

public class WidgetHider {
    private Map<CheckBox, Control> widgetMap;

    public WidgetHider() {
        widgetMap = new HashMap<>();
        initializeComponents();
    }

    private void initializeComponents() {
        TextField textField = new TextField("Текстовое поле");
        Slider slider = new Slider(0, 100, 50);
        ProgressBar progressBar = new ProgressBar(0.5);
        DatePicker datePicker = new DatePicker();
        
        CheckBox check1 = createCheckBox("Показать текстовое поле", textField, true);
        CheckBox check2 = createCheckBox("Показать слайдер", slider, true);
        CheckBox check3 = createCheckBox("Показать прогресс бар", progressBar, true);
        CheckBox check4 = createCheckBox("Показать выбор даты", datePicker, true);
        
        widgetMap.put(check1, textField);
        widgetMap.put(check2, slider);
        widgetMap.put(check3, progressBar);
        widgetMap.put(check4, datePicker);
    }

    private CheckBox createCheckBox(String text, Control control, boolean selected) {
        CheckBox checkBox = new CheckBox(text);
        checkBox.setSelected(selected);
        checkBox.selectedProperty().addListener((obs, oldVal, newVal) -> {
            control.setVisible(newVal);
        });
        return checkBox;
    }

    public HBox createContent() {
        VBox controlsBox = new VBox(10);
        VBox widgetsBox = new VBox(10);
        
        for (CheckBox checkBox : widgetMap.keySet()) {
            controlsBox.getChildren().add(checkBox);
            widgetsBox.getChildren().add(widgetMap.get(checkBox));
        }
        
        HBox layout = new HBox(20, controlsBox, widgetsBox);
        layout.setPadding(new Insets(10));
        return layout;
    }
}