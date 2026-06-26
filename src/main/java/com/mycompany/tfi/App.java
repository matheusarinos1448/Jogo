package com.mycompany.tfi;

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;

public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {

        scene = new Scene(loadFXML("Menu"), 1280, 720);

        stage.setTitle("The Forgotten Island");
        stage.setScene(scene);

        // Janela maximizada
        stage.setMaximized(true);

        // F11 para fullscreen
        scene.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.F11) {
                stage.setFullScreen(!stage.isFullScreen());
            }
        });

        stage.show();
    }

    public static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {

        FXMLLoader loader = new FXMLLoader(
                App.class.getResource("/fxml/" + fxml + ".fxml")
        );

        return loader.load();
    }

    public static void main(String[] args) {
        launch();
    }
}