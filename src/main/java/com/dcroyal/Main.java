package com.dcroyal;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        // Load the Login screen first
        FXMLLoader loader = new FXMLLoader(
                Main.class.getResource("/com/dcroyal/view/login.fxml")
        );

        Scene scene = new Scene(loader.load());

        // Apply the CSS stylesheet to the scene
        scene.getStylesheets().add(
                Main.class.getResource("/com/dcroyal/css/style.css").toExternalForm()
        );

        // Set window title and show
        stage.setTitle("DC Royal Printing — Staff Login");
        stage.setScene(scene);
        stage.setMinWidth(960);
        stage.setMinHeight(640);
        stage.setWidth(1180);
        stage.setHeight(760);
        stage.setResizable(true);
        stage.setMaximized(true);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
