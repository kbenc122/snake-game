package org.example.thesiswork;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.thesiswork.ui.MenuController;
import org.example.thesiswork.util.Constants;

import java.io.IOException;

public class Main extends Application {

    public static void showMenu(Stage stage) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    Main.class.getResource("/org/example/thesiswork/menu.fxml"));

            Parent root = loader.load();

            stage.setScene(new Scene(
                    root,
                    Constants.width * Constants.cornersize,
                    Constants.height * Constants.cornersize
            ));


            stage.show();
            stage.setMaximized(false);
            Platform.runLater(() -> stage.setMaximized(true));

        } catch (IOException e) {
            System.out.println("Error");
        }
    }
    @Override
    public void start(Stage stage) {

        showMenu(stage);
    }

    public static void main(String[] args) {
        launch();
    }
}

