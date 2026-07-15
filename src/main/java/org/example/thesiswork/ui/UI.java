package org.example.thesiswork.ui;

import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import org.example.thesiswork.game.snake.Snake;
import org.example.thesiswork.util.Constants;
import org.example.thesiswork.util.GameSettings;
import org.example.thesiswork.util.Highscore;

public class UI extends Constants {

    public final VBox root = new VBox();
    public final Scene scene = new Scene(root, width * cornersize, height * cornersize);
    public final Canvas canvas = new Canvas(width * cornersize, height * cornersize);
    public final GraphicsContext gc = canvas.getGraphicsContext2D();

    public Scene getScene() {
        return scene;
    }

    public GraphicsContext getGc() {
        return gc;
    }

    public  void init(Stage stage)
    {
        root.getChildren().add(canvas);
        root.setAlignment(Pos.CENTER);
    String backUrl = UI.class.getResource("/org/example/thesiswork/Images/back.png").toExternalForm();

        root.setStyle("-fx-background-image: url('" + backUrl + "');" +
                "-fx-background-size: cover;" +
                "-fx-background-position: center;" +
                "-fx-background-repeat: no-repeat;");

        stage.setFullScreen(false);
        stage.setTitle("Snake");
        stage.setScene(scene);
        stage.setMaximized(false);
        stage.show();

        Platform.runLater(() -> stage.setMaximized(true));
    }
    public void score(Snake snake)
    {
        int highScore = Highscore.getHighScore(GameSettings.gamemode);
        gc.setFill(Color.WHITE);
        gc.setFont(new Font("Trebuchet MS",13));
        gc.fillText("Score: " + Constants.score,35,42);
        gc.fillText("High score: " + highScore, 670, 42);
    }
}
