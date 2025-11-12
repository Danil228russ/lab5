package lab5;
import javafx.scene.Scene;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;

public class TabManager {
    private WordSwitcher wordSwitcher;
    private WidgetHider widgetHider;
    private RestaurantOrder restaurantOrder;
    private Calculator calculator;
    private TextFlag textFlag;

    public TabManager() {
        this.wordSwitcher = new WordSwitcher();
        this.widgetHider = new WidgetHider();
        this.restaurantOrder = new RestaurantOrder();
        this.calculator = new Calculator();
        this.textFlag = new TextFlag();
    }

    public Scene createMainScene() {
        TabPane tabPane = new TabPane();
        
        tabPane.getTabs().addAll(
            createTab("Word Switcher", wordSwitcher.createContent()),
            createTab("Widget Hider", widgetHider.createContent()),
            createTab("Restaurant Order", restaurantOrder.createContent()),
            createTab("Calculator", calculator.createContent()),
            createTab("Text Flag", textFlag.createContent())
        );
        
        return new Scene(tabPane, 600, 500);
    }

    private Tab createTab(String title, javafx.scene.Node content) {
        Tab tab = new Tab(title);
        tab.setContent(content);
        tab.setClosable(false);
        return tab;
    }
}