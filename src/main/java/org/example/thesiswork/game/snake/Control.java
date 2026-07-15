package org.example.thesiswork.game.snake;

import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import org.example.thesiswork.game.Directions;

public class Control {

    private static Directions dir = Directions.left;

    public Control(Directions dir) {
        Control.dir = dir;
    }

    public static Directions getDir() {
        return dir;
    }

    public static void setDir(Directions dir) {
        Control.dir = dir;
    }

    public static void controles(Scene scene) {
        scene.addEventFilter(KeyEvent.KEY_PRESSED, key ->
        {
            if (key.getCode() == KeyCode.W && dir != Directions.down) {
                dir = Directions.up;
            }
            if (key.getCode() == KeyCode.A && dir != Directions.right) {
                dir = Directions.left;
            }
            if (key.getCode() == KeyCode.S && dir != Directions.up) {
                dir = Directions.down;
            }
            if (key.getCode() == KeyCode.D && dir != Directions.left) {
                dir = Directions.right;
            }

        });
    }
}
