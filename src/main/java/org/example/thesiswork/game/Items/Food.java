package org.example.thesiswork.game.Items;

import org.example.thesiswork.game.Images.Images;
import org.example.thesiswork.game.Sounds.Sounds;
import org.example.thesiswork.game.snake.Snake;
import org.example.thesiswork.game.snake.SnakeUnit;
import org.example.thesiswork.ui.UI;
import org.example.thesiswork.util.Constants;
import org.example.thesiswork.util.Position;


import java.util.Random;
import java.util.Set;

public class Food extends Unit {

    public Food()
    {
        super(0,0);
    }
    public void eatFood(Snake snake, Food food, Set<Position> occupied)
   {
       if(this.x == snake.getSnakeBody().get(0).x && this.y == snake.getSnakeBody().get(0).y)
       {
           snake.getSnakeBody().add(new SnakeUnit(-1,-1));
           Constants.score++;
           occupied.remove(new Position(food.x,food.y));
           generateRandomFood(food,snake,occupied);
           Sounds.playEatSound();

       }
   }
   public static void generateRandomFood(Food food, Snake snake, Set<Position> occupied )
   {
       Random rand = new Random();
       start:
       while (true) {
           food.x = rand.nextInt(Constants.width - 3) + 1;
           food.y = rand.nextInt(Constants.height - 3) + 1;

           for (Unit c : snake.getSnakeBody()) {
               if (c.x == food.x && c.y == food.y) {
                   continue start ;
               }
           }
           if (occupied.contains(new Position(food.x, food.y))) {
               continue start;
           }

           occupied.add(new Position(food.x,food.y));
           break;
       }
   }


    @Override
    public void draw(UI ui) {
        ui.getGc().drawImage(Images.apple,this.x * Constants.cornersize, this.y * Constants.cornersize, Constants.cornersize, Constants.cornersize);
    }
}
