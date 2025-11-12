package lab5;

import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        TabManager tabManager = new TabManager();
        primaryStage.setTitle("Combined JavaFX Application");
        primaryStage.setScene(tabManager.createMainScene());
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}