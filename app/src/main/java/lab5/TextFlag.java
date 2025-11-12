package lab5;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

public class TextFlag {
    private ToggleGroup stripe1Group;
    private ToggleGroup stripe2Group;
    private ToggleGroup stripe3Group;
    private String[] colors;
    private Color[] colorValues;

    public TextFlag() {
        initializeComponents();
    }

    private void initializeComponents() {
        stripe1Group = new ToggleGroup();
        stripe2Group = new ToggleGroup();
        stripe3Group = new ToggleGroup();
        
        colors = new String[]{"Красный", "Синий", "Зелёный", "Жёлтый", "Белый"};
        colorValues = new Color[]{Color.RED, Color.BLUE, Color.GREEN, Color.YELLOW, Color.WHITE};
    }

    private VBox createStripeSelector(String stripeName, ToggleGroup group) {
        VBox stripeBox = new VBox(5);
        stripeBox.setPadding(new Insets(5));
        
        Label stripeLabel = new Label(stripeName);
        stripeBox.getChildren().add(stripeLabel);
        
        for (int i = 0; i < colors.length; i++) {
            RadioButton radioButton = new RadioButton(colors[i]);
            radioButton.setToggleGroup(group);
            radioButton.setUserData(colors[i]);
            
            if (i == 0) {
                radioButton.setSelected(true);
            }
            
            stripeBox.getChildren().add(radioButton);
        }
        
        return stripeBox;
    }

    public VBox createContent() {
        VBox stripe1Box = createStripeSelector("Полоса 1:", stripe1Group);
        VBox stripe2Box = createStripeSelector("Полоса 2:", stripe2Group);
        VBox stripe3Box = createStripeSelector("Полоса 3:", stripe3Group);
        
        HBox stripesContainer = new HBox(10, stripe1Box, stripe2Box, stripe3Box);
        
        Button drawButton = new Button("Нарисовать");
        Label resultLabel = new Label();
        
        drawButton.setOnAction(e -> {
            String color1 = getSelectedColor(stripe1Group);
            String color2 = getSelectedColor(stripe2Group);
            String color3 = getSelectedColor(stripe3Group);
            
            resultLabel.setText(color1 + ", " + color2 + ", " + color3);
        });
        
        VBox layout = new VBox(15, new Label("Выберите цвета для флага:"), stripesContainer, drawButton, resultLabel);
        layout.setPadding(new Insets(15));
        
        return layout;
    }
    
    private String getSelectedColor(ToggleGroup group) {
        RadioButton selected = (RadioButton) group.getSelectedToggle();
        return selected != null ? (String) selected.getUserData() : "Не выбрано";
    }
}