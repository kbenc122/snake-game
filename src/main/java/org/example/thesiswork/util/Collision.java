package org.example.thesiswork.util;

import org.example.thesiswork.game.Directions;
import org.example.thesiswork.game.Items.Cannon;
import org.example.thesiswork.game.Items.Obstacles;
import org.example.thesiswork.game.Items.Projectile;
import org.example.thesiswork.game.Sounds.Sounds;
import org.example.thesiswork.game.snake.Snake;
import org.example.thesiswork.game.snake.SnakeUnit;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Collision {

    public static boolean collisionSnakeObstacle(List<Obstacles> obstacles, Snake snake) {


            for (Obstacles o : obstacles) {
                    for (int i = 0; i < snake.getSnakeBody().size(); i++) {
                        if (o.x == snake.getSnakeBody().get(i).x && o.y == snake.getSnakeBody().get(i).y) {
                            return true;
                        }
                    }

            }
            return false;
    }
    public static boolean collisionSnakeCannon(List<Cannon> cannons, Snake snake) {


        for (Cannon c : cannons) {
            for (int i = 0; i < snake.getSnakeBody().size(); i++) {
                if (c.x == snake.getSnakeBody().get(i).x && c.y == snake.getSnakeBody().get(i).y) {
                    return true;
                }
            }

        }
        return false;
    }

    public static boolean collisionSnakeProjectile(Snake snake, List<Projectile> projectiles) {
        for(Projectile projectile : projectiles)
        {
            for(int i = 0; i < snake.getSnakeBody().size(); i++)
            {
                if(projectile.x == snake.getSnakeBody().get(i).x && projectile.y == snake.getSnakeBody().get(i).y)
                {
                    if(snake.getSnakeBody().size() <= 3)
                    {
                        return true;
                    }
                    Sounds.playCollisionSound();
                    List<SnakeUnit> removable = new ArrayList<>();
                    removable.add(snake.getSnakeBody().get(snake.getSnakeBody().size()- 1));
                    snake.getSnakeBody().removeAll(removable);
                    Constants.score--;
                    break;
                }
            }
        }
        return false;
    }

    public static boolean snakeLeavesScreen(Snake snake) {
        if(snake.getSnakeBody().get(0).x >= Constants.width - 1 || snake.getSnakeBody().get(0).x <= 0 )
        {
            return true;
        }
        else if(snake.getSnakeBody().get(0).y >= Constants.height - 1 || snake.getSnakeBody().get(0).y <= 0)
        {
            return true;
        }
        return false;
    }
    public static void collisionProjectileObstacle(List<Obstacles> obstacles, List<Projectile> projectiles) {
        for(Obstacles o: obstacles) {
        for (Projectile p : projectiles) {

            if (o.x == p.x && o.y == p.y) {

                if (Objects.equals(p.getIdentifier(), Directions.left)) {
                    p.x = 0;
                }
                else if (Objects.equals(p.getIdentifier(), Directions.right)) {
                    p.x = Constants.width - 1;
                }
                else if (Objects.equals(p.getIdentifier(), Directions.up)) {
                    p.y = 0;
                }
                else if (Objects.equals(p.getIdentifier(), Directions.down)) {
                    p.y = Constants.height - 1;
                }
            }
        }
    }
    }
    }

