package org.example.thesiswork.game.snake;

import javafx.scene.image.Image;
import org.example.thesiswork.game.Images.Images;
import org.example.thesiswork.game.Items.Unit;
import org.example.thesiswork.ui.UI;
import org.example.thesiswork.util.Constants;

import java.util.ArrayList;
import java.util.List;

public class Snake extends Unit {
    private List<SnakeUnit> snakeBody = new ArrayList<>();
    public double speed = 3;

    public List<SnakeUnit> getSnakeBody() {
        return snakeBody;
    }

    public double getSpeed() {
        return speed;
    }

    public Snake(int x, int y) {
        super(x, y);
        snakeBody.add(new SnakeUnit(Constants.width/2, Constants.height/2));
        snakeBody.add(new SnakeUnit(Constants.width/2, Constants.height/2));
        snakeBody.add(new SnakeUnit(Constants.width/2, Constants.height/2));
    }



    @Override
    public void draw(UI ui)
    {
        Image image = null;
        Image tailImage;
        SnakeUnit tail = this.getSnakeBody().get(this.getSnakeBody().size()-1);
        SnakeUnit beforeTail = this.getSnakeBody().get(this.getSnakeBody().size()-2);
        switch (Control.getDir()) {
            case up -> image = Images.snakeHeadUp;
            case down -> image = Images.snakeHeadDown;
            case left -> image = Images.snakeHeadLeft;
            case right -> image = Images.snakeHeadRight;
        }
        ui.getGc().drawImage(image,this.getSnakeBody().get(0).x* Constants.cornersize,this.getSnakeBody().get(0).y* Constants.cornersize, Constants.cornersize, Constants.cornersize);

        for(int i = 1; i < this.getSnakeBody().size() - 1; i++)
        {
            SnakeUnit previous = this.getSnakeBody().get(i - 1);
            SnakeUnit current = this.getSnakeBody().get(i);
            SnakeUnit next = this.getSnakeBody().get(i + 1);


            boolean left =
                    previous.x < current.x || next.x < current.x;
            boolean right =
                    previous.x > current.x || next.x > current.x;
            boolean up =
                    previous.y < current.y || next.y < current.y;
            boolean down =
                    previous.y > current.y || next.y > current.y;

           if(left && up)
           {image = Images.snakeTurnLeftUp;}
           else if(left && down)
           {image = Images.snakeTurnLeftDown;}
           else if(right && up)
            {image = Images.snakeTurnRightUp;}
           else if(right && down)
           {image = Images.snakeTurnRightDown;}
           else if(left && right)
           {image = Images.snakeBodyHorizontal;}
           else
           {image = Images.snakeBodyVertical;}
            ui.getGc().drawImage(image,this.getSnakeBody().get(i).x* Constants.cornersize,this.getSnakeBody().get(i).y* Constants.cornersize, Constants.cornersize, Constants.cornersize);

        }
        if (beforeTail.x < tail.x) {
            tailImage = Images.snakeTailLeft;
        } else if (beforeTail.x > tail.x) {
            tailImage = Images.snakeTailRight;
        } else if (beforeTail.y < tail.y) {
            tailImage = Images.snakeTailUp;
        } else {
            tailImage = Images.snakeTailDown;
        }
        ui.getGc().drawImage(tailImage, this.getSnakeBody().get(this.getSnakeBody().size()- 1).x* Constants.cornersize,
                this.getSnakeBody().get(this.getSnakeBody().size()- 1).y* Constants.cornersize, Constants.cornersize, Constants.cornersize );
    }
    public boolean selfDestroy(Snake snake)
    {
        for(int i = 1; i <snake.getSnakeBody().size(); i++)
        {
            if(snake.getSnakeBody().get(0).x == snake.getSnakeBody().get(i).x &&
                snake.getSnakeBody().get(0).y == snake.getSnakeBody().get(i).y )
            {
                return true;
            }
        }
        return false;
    }
    public void reset() {
        snakeBody.clear();
        snakeBody.add(new SnakeUnit(Constants.width / 2, Constants.height / 2));
        snakeBody.add(new SnakeUnit(Constants.width / 2, Constants.height / 2));
        snakeBody.add(new SnakeUnit(Constants.width / 2, Constants.height / 2));
        speed = 3;
    }


}
