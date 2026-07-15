package org.example.thesiswork.game.GameLoop;

import javafx.animation.AnimationTimer;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;
import org.example.thesiswork.Main;
import org.example.thesiswork.game.Directions;
import org.example.thesiswork.game.Initialization;
import org.example.thesiswork.game.Items.*;
import org.example.thesiswork.game.Sounds.Sounds;
import org.example.thesiswork.game.snake.Control;
import org.example.thesiswork.game.snake.Snake;
import org.example.thesiswork.ui.UI;
import org.example.thesiswork.util.GameState;
import org.example.thesiswork.util.Position;

import java.io.IOException;
import java.util.List;
import java.util.Set;

import static org.example.thesiswork.game.GameLoop.Tick.tick;


public class Animation{



    public void setAnimation(Snake snake, UI ui, GraphicsContext gc, Food food,
                             List<Cannon> cannons, List<Obstacles> obstacles, List<Projectile> projectiles, Set<Position> occupied, Stage stage)
    {
        new AnimationTimer()
        {
            long lastTick = 0;
            GameState state = GameState.RUNNING;

            {
                ui.getScene().addEventFilter(KeyEvent.KEY_PRESSED, key -> {
                    if (key.getCode() == KeyCode.P) {
                        if (state == GameState.RUNNING) {
                            state = GameState.PAUSED;
                            Sounds.pauseBackgroundMusic();
                        } else if (state == GameState.PAUSED) {
                            state = GameState.RUNNING;
                            Sounds.playBackgroundMusic();
                        }
                    }
                    if (key.getCode() == KeyCode.R && state == GameState.GAME_OVER) {
                        Initialization.setupLevel(snake, food, obstacles,cannons, projectiles, occupied);
                        state = GameState.RUNNING;
                        Sounds.stopBackgroundMusic();
                        Sounds.playBackgroundMusic();
                        Control.setDir(Directions.left);
                        lastTick = 0;
                    }
                    if (key.getCode() == KeyCode.M && state == GameState.GAME_OVER) {
                        stop();
                        Sounds.stopBackgroundMusic();
                        Main.showMenu(stage);
                    }
                    if (key.getCode() == KeyCode.M && state == GameState.PAUSED) {
                        stop();
                        Sounds.stopBackgroundMusic();
                        Main.showMenu(stage);
                    }


                });
            }
            public void handle(long now) {

                if(lastTick == 0) {
                    lastTick = now;
                    state = tick(gc, snake, ui,food,cannons,obstacles,projectiles,occupied,state);

                    return;
                }
                if(now - lastTick > 500000000 / 3 )
                {

                    lastTick = now;
                    state = tick(gc, snake, ui,food,cannons,obstacles,projectiles,occupied,state);
                }


            }
        }.start();

    }


}
