package lab5;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.HashMap;
import java.util.Map;

public class RestaurantOrder {
    private Map<CheckBox, MenuItem> menuItems;
    private Map<CheckBox, Spinner<Integer>> quantitySpinners;
    private TextArea receiptArea;
    private DoubleProperty totalCost;
    private ObservableList<OrderItem> orderItems;

    public RestaurantOrder() {
        menuItems = new HashMap<>();
        quantitySpinners = new HashMap<>();
        totalCost = new SimpleDoubleProperty(0);
        orderItems = FXCollections.observableArrayList();
        initializeComponents();
    }

    private void initializeComponents() {
        receiptArea = new TextArea();
        receiptArea.setEditable(false);
        receiptArea.setPrefHeight(200);
        
        createMenuItems();
    }

    private void createMenuItems() {
        addMenuItem("Салат Цезарь", 450);
        addMenuItem("Борщ", 300);
        addMenuItem("Стейк", 1200);
        addMenuItem("Пицца", 800);
        addMenuItem("Кофе", 200);
    }

    private void addMenuItem(String name, double price) {
        CheckBox checkBox = new CheckBox(name);
        MenuItem menuItem = new MenuItem(name, price);
        Spinner<Integer> spinner = new Spinner<>(0, 10, 0);
        spinner.setDisable(true);
        spinner.setPrefWidth(60);
        
        menuItems.put(checkBox, menuItem);
        quantitySpinners.put(checkBox, spinner);
        
        setupCheckBoxListeners(checkBox, spinner);
        setupSpinnerListeners(checkBox, spinner);
    }

    private void setupCheckBoxListeners(CheckBox checkBox, Spinner<Integer> spinner) {
        checkBox.selectedProperty().addListener((obs, oldVal, newVal) -> {
            spinner.setDisable(!newVal);
            if (newVal && spinner.getValue() == 0) {
                spinner.getValueFactory().setValue(1);
            }
            updateReceipt();
        });
    }

    private void setupSpinnerListeners(CheckBox checkBox, Spinner<Integer> spinner) {
        spinner.valueProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal > 0) {
                checkBox.setSelected(true);
            }
            updateReceipt();
        });
    }

    private void updateReceipt() {
        StringBuilder receipt = new StringBuilder();
        double total = 0;
        
        for (CheckBox checkBox : menuItems.keySet()) {
            if (checkBox.isSelected()) {
                MenuItem item = menuItems.get(checkBox);
                int quantity = quantitySpinners.get(checkBox).getValue();
                double itemTotal = item.getPrice() * quantity;
                
                receipt.append(String.format("%s - %d x %.2f = %.2f руб.\n", 
                    item.getName(), quantity, item.getPrice(), itemTotal));
                total += itemTotal;
            }
        }
        
        receiptArea.setText(receipt.toString());
        totalCost.set(total);
    }

    public VBox createContent() {
        VBox menuBox = new VBox(10);
        menuBox.setPadding(new Insets(10));
        
        for (CheckBox checkBox : menuItems.keySet()) {
            Spinner<Integer> spinner = quantitySpinners.get(checkBox);
            HBox itemBox = new HBox(10, checkBox, new Label("Количество:"), spinner);
            menuBox.getChildren().add(itemBox);
        }
        
        Label totalLabel = new Label();
        totalLabel.textProperty().bind(totalCost.asString("Итого: %.2f руб."));
        
        VBox layout = new VBox(10, new Label("Меню:"), menuBox, new Label("Чек:"), receiptArea, totalLabel);
        layout.setPadding(new Insets(10));
        return layout;
    }
    
    private static class OrderItem {
        String name;
        int quantity;
        double price;
    }
}