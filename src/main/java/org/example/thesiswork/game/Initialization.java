package org.example.thesiswork.game;

import org.example.thesiswork.game.Items.Cannon;
import org.example.thesiswork.game.Items.Food;
import org.example.thesiswork.game.Items.Obstacles;
import org.example.thesiswork.game.Items.Projectile;
import org.example.thesiswork.game.Maps.*;
import org.example.thesiswork.game.snake.Snake;
import org.example.thesiswork.util.*;

import java.util.List;
import java.util.Set;

public class Initialization {

    public static void setupLevel(Snake snake, Food food, List<Obstacles> obstacles, List<Cannon> cannons, List<Projectile> projectiles, Set<Position> occupied){

        occupied.clear();
        obstacles.clear();
        cannons.clear();
        projectiles.clear();

        snake.reset();
        Constants.score = 0;

        //Map1
        if(GameSettings.gamemode == GameMode.MAP1) {
            Map map1 = new Map1();
            obstacles.addAll(GenerateMap.generateObstacles(map1.mapLayout(),occupied));
            cannons.addAll(GenerateMap.generateCannons(map1.mapLayout()));
            for(Obstacles o : obstacles)
            {
                occupied.add(new Position(o.x,o.y));
            }

            for(Cannon c : cannons)
            {
                occupied.add(new Position(c.x,c.y));
            }

            for(Cannon c: cannons)
            {
                Cannon.generateProjectile(projectiles,c.x,c.y);
            }
        }
        if(GameSettings.gamemode == GameMode.MAP2) {
            Map map2 = new Map2();
            obstacles.addAll(GenerateMap.generateObstacles(map2.mapLayout(),occupied));
            cannons.addAll(GenerateMap.generateCannons(map2.mapLayout()));

            for(Cannon c: cannons)
            {
                Cannon.generateProjectile(projectiles, c.x, c.y);
            }
        }
        //  Food generálás
        Food.generateRandomFood(food,snake,occupied);

        if(GameSettings.gamemode == GameMode.RANDOMIZED) {
            Map RandomMap = new RandomMap();
            int obstacleAmount = GameSettings.obstacleCount;

            //Cannon,Projectile generálás
            cannons.addAll(Cannon.generateCannon(occupied,GameSettings.cannonCount,projectiles));

            if (obstacleAmount == 10)
            {
                //Obstacle2x2 generálás
                obstacles.addAll(Obstacles.createRandomObstacle2x2(snake,occupied,3));

                //ObstacleL generálás
                obstacles.addAll(Obstacles.createRandomObstacleL(snake,occupied, 2));

                // 1x1 Obstacle generálás
                obstacles.addAll(Obstacles.createRandom1x1(snake,occupied,5));

            }
            else if(obstacleAmount == 20)
            {
                //Obstacle2x2 generálás
                obstacles.addAll(Obstacles.createRandomObstacle2x2(snake,occupied,5));

                //ObstacleL generálás
                obstacles.addAll(Obstacles.createRandomObstacleL(snake,occupied, 5));

                // 1x1 Obstacle generálás
                obstacles.addAll(Obstacles.createRandom1x1(snake,occupied,10));
            }
            else if(obstacleAmount == 30)
            {
                //Obstacle2x2 generálás
                obstacles.addAll(Obstacles.createRandomObstacle2x2(snake,occupied,7));

                //ObstacleL generálás
                obstacles.addAll(Obstacles.createRandomObstacleL(snake,occupied, 8));

                // 1x1 Obstacle generálás
                obstacles.addAll(Obstacles.createRandom1x1(snake,occupied,15));
            }

            List<Obstacles> RandomObstacles = GenerateMap.generateObstacles(RandomMap.mapLayout(),occupied);
            obstacles.addAll(RandomObstacles);
            for (Obstacles obstacle : RandomObstacles) {
                occupied.add(new Position(obstacle.x, obstacle.y));
            }
        }
        if(GameSettings.gamemode == GameMode.ORIGINAL)
        {
            Map RandomMap = new RandomMap();
            obstacles.addAll(GenerateMap.generateObstacles(RandomMap.mapLayout(),occupied));
        }




    }
}
