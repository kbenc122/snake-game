package org.example.thesiswork.game.GameLoop;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import org.example.thesiswork.game.Images.Images;
import org.example.thesiswork.game.Items.*;
import org.example.thesiswork.game.Sounds.Sounds;
import org.example.thesiswork.game.snake.Control;
import org.example.thesiswork.game.snake.Snake;
import org.example.thesiswork.ui.UI;
import org.example.thesiswork.util.*;

import java.util.List;
import java.util.Set;

public class Tick {

    public static GameState tick(GraphicsContext gc, Snake snake, UI ui, Food food,
                                 List<Cannon> cannons, List<Obstacles> obstacles, List<Projectile> projectiles, Set<Position> occupied, GameState state) {
        if (state == GameState.GAME_OVER) {
            gc.setFill(Color.RED);
            gc.setFont(new Font("Verdana", 50));
            gc.fillText("GAME OVER", 250, 400);
            gc.setFont(new Font("Trebuchet MS", 20));
            gc.fillText("(R) restart, (M) menu", 300, 460);

            return state;
        }

        if (state == GameState.PAUSED) {
            gc.setFill(Color.WHITE);
            gc.setFont(new Font("verdana", 50));
            gc.fillText("PAUSED", 300, 400);
            gc.setFont(new Font("Trebuchet MS", 20));
            gc.fillText("(M) menu", 350, 460);
            return state;
        }
        for (int i = snake.getSnakeBody().size() - 1; i >= 1; i--) {
            snake.getSnakeBody().get(i).x = snake.getSnakeBody().get(i - 1).x;
            snake.getSnakeBody().get(i).y = snake.getSnakeBody().get(i - 1).y;

        }
        Projectile.move(projectiles);

        switch (Control.getDir()) {
            case up:
                snake.getSnakeBody().get(0).y--;
                break;
            case down:
                snake.getSnakeBody().get(0).y++;
                break;
            case left:
                snake.getSnakeBody().get(0).x--;
                break;
            case right:
                snake.getSnakeBody().get(0).x++;
                break;

        }
        gc.drawImage(Images.background_green, 0, 0, Constants.width * Constants.cornersize, Constants.height * Constants.cornersize);

        food.eatFood(snake,food,occupied);
        for(Obstacles o : obstacles)
        {
            o.draw(ui);
        }
        for(Cannon c : cannons)
        {
            c.draw(ui);
        }
        for(Projectile p : projectiles)
        {
            p.draw(ui);
        }
        food.draw(ui);

        snake.draw(ui);

        ui.score(snake);

        Collision.collisionProjectileObstacle(obstacles,projectiles);

        if (Collision.collisionSnakeObstacle(obstacles, snake) ||
                Collision.collisionSnakeCannon(cannons, snake) ||
                Collision.snakeLeavesScreen(snake) ||
                Collision.collisionSnakeProjectile(snake,projectiles) ||
                snake.selfDestroy(snake)) {
            Highscore.saveHighScore(GameSettings.gamemode,Constants.score);
            Sounds.stopBackgroundMusic();
            Sounds.playGameOverSound();
            state = GameState.GAME_OVER;
        }


    return state;
    }
}
