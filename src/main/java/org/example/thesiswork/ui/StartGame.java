package org.example.thesiswork.ui;

import javafx.stage.Stage;
import org.example.thesiswork.game.GameLoop.Animation;
import org.example.thesiswork.game.Images.Images;
import org.example.thesiswork.game.Initialization;
import org.example.thesiswork.game.Items.*;
import org.example.thesiswork.game.Sounds.Sounds;
import org.example.thesiswork.game.snake.Control;
import org.example.thesiswork.game.snake.Snake;
import org.example.thesiswork.util.GameSettings;
import org.example.thesiswork.util.Position;
import org.example.thesiswork.util.GameState;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class StartGame {


    public static void startG(Stage stage) {
        UI ui = new UI();
        ui.init(stage);

        Snake snake = new Snake(0, 0);
        Food food = new Food();

        List<Obstacles> obstacles = new ArrayList<>();
        List<Cannon> cannons = new ArrayList<>();
        List<Projectile> projectiles = new ArrayList<>();
        Set<Position> occupied = new HashSet<>();
        GameState state = GameState.RUNNING;

        Images.loadskin(GameSettings.skin);

        Initialization.setupLevel(snake,food,obstacles,cannons,projectiles,occupied);

        //Animation hívás
        Animation animation = new Animation();

        animation.setAnimation(
                snake, ui, ui.getGc(),
                food, cannons, obstacles, projectiles, occupied,stage);

        Control.controles(ui.getScene());

        Sounds.playBackgroundMusic();
    }
}
