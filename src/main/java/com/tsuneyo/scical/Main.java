package com.tsuneyo.scical;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(
                Main.class.getResource("/fxml/main-view.fxml")
        );

        Scene scene = new Scene(loader.load());
        scene.getStylesheets().add(
                Main.class.getResource("/css/style.css").toExternalForm()
        );

        stage.setTitle("Scical");
        stage.setScene(scene);
        stage.setMinWidth(360);
        stage.setMinHeight(520);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
