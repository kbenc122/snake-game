package org.example.thesiswork.game.Items;

import javafx.scene.image.Image;
import org.example.thesiswork.game.Images.Images;
import org.example.thesiswork.game.snake.Snake;
import org.example.thesiswork.ui.UI;
import org.example.thesiswork.util.Constants;
import org.example.thesiswork.util.Position;

import java.util.*;

public class Obstacles extends Unit {

    String obstaclesType = null;

    public Obstacles() {
        super(0, 0);

    }

    public Obstacles(int x, int y) {
        super(x, y);
    }

    public Obstacles(int x, int y, String obstaclesType) {
        super(x, y);
        this.obstaclesType = obstaclesType;

    }

    public static List<Obstacles> createRandom1x1(Snake snake, Set<Position> occupied, int amount) {
        Random random = new Random();
        int margin = 2;

        Position p;
        List<Obstacles> obstacles = new ArrayList<>();
        for (int i = 0; i < amount; i++) {
            Start:
            while (true) {
                p = new Position(random.nextInt(Constants.width - 2 * margin -1 ) + margin, random.nextInt(Constants.height - 2 * margin - 1) + margin);

                if (occupied.contains(p)) {
                    continue Start;
                }
                for (Unit c : snake.getSnakeBody()) {
                    if (c.x == p.x() && c.y == p.y()) {
                        continue Start;
                    }
                }
                break;
            }
            occupied.add(p);
           obstacles.add(new Obstacles(p.x(),p.y()));
        }
        return obstacles;
    }

    public static List<Obstacles> createRandomObstacleL(Snake snake, Set<Position> occupied, int amount) {
        Random random = new Random();
        int margin = 2;

        Position p0;
        Position p1;
        Position p2;
        Position p3;
        List<Obstacles> obstacles = new ArrayList<>();
        for (int i = 0; i < amount; i++) {
            Start:
            while (true) {
                p0 = new Position(
                        random.nextInt(Constants.width - 2 * margin - 1) + margin,
                        random.nextInt(Constants.height - 2 * margin - 1) + margin);
                p1 = new Position(p0.x() + 1, p0.y());
                p2 = new Position(p0.x(), p0.y() - 1);
                p3 = new Position(p0.x() + 1, p0.y() + 1);

                if (occupied.contains(p0) || occupied.contains(p1) || occupied.contains(p2)) {
                    continue Start;
                }
                for (Unit c : snake.getSnakeBody()) {
                    if ((c.x == p0.x() && c.y == p0.y()) ||
                            (c.x == p1.x() && c.y == p1.y()) ||
                            (c.x == p2.x() && c.y == p2.y())) {
                        continue Start;
                    }
                }
                break;
            }
            occupied.add(p0);
            occupied.add(p1);
            occupied.add(p2);
            occupied.add(p3);
            obstacles.addAll(List.of(new Obstacles(p0.x(),p0.y()),new Obstacles(p1.x(),p1.y()),new Obstacles(p2.x(),p2.y())));
        }
        return obstacles;
    }

    public static List<Obstacles> createRandomObstacle2x2(Snake snake, Set<Position> occupied, int amount) {
        Random random = new Random();
        int margin = 2;
        Position p0;
        Position p1;
        Position p2;
        Position p3;
        List<Obstacles> obstacles = new ArrayList<>();

        for (int i = 0; i < amount; i++) {
            Start:
            while (true) {


                p0 = new Position(
                        random.nextInt(Constants.width - 2 * margin - 1) + margin,
                        random.nextInt(Constants.height - 2 * margin - 1) + margin);
                p1 = new Position(p0.x(), p0.y() + 1);
                p2 = new Position(p0.x() + 1, p0.y());
                p3 = new Position(p0.x() + 1, p0.y() + 1);


                if (occupied.contains(p0) || occupied.contains(p1) || occupied.contains(p2) || occupied.contains(p3)) {
                    continue;
                }


                for (Unit c : snake.getSnakeBody()) {
                    if ((c.x == p0.x() && c.y == p0.y()) ||
                            (c.x == p1.x() && c.y == p1.y()) ||
                            (c.x == p2.x() && c.y == p2.y() ||
                                    (c.x == p3.x() && c.y == p3.y()))) {
                        continue Start;
                    }
                }
                break;
            }
            occupied.add(p0);
            occupied.add(p1);
            occupied.add(p2);
            occupied.add(p3);
            obstacles.addAll(List.of(new Obstacles(p0.x(),p0.y()),new Obstacles(p1.x(),p1.y()),new Obstacles(p2.x(),p2.y()),new Obstacles(p3.x(),p3.y())));

        }
        return obstacles;
    }



    @Override
    public void draw(UI ui) {
        Image image = Images.bush1;
        if(Objects.equals(this.obstaclesType, "bush1"))
        {image = Images.bush1;}
        else if(Objects.equals(this.obstaclesType, "bush2"))
        {image = Images.bush2;}
        else if(Objects.equals(this.obstaclesType, "bush3"))
        {image = Images.bush3;}
        else if(Objects.equals(this.obstaclesType, "bush4"))
        {image = Images.bush4;}
        else if(Objects.equals(this.obstaclesType, "stone1"))
        {image = Images.stone1;}
        else if(Objects.equals(this.obstaclesType, "stone2"))
        {image = Images.stone2;}
        else if(Objects.equals(this.obstaclesType, "stone3"))
        {image = Images.stone3;}
        else if(Objects.equals(this.obstaclesType, "stone4"))
        {image = Images.stone4;}
        else if(Objects.equals(this.obstaclesType, "mossy_stone"))
        {image = Images.mossy_stone;}
        ui.getGc().drawImage(image,this.x * Constants.cornersize, this.y * Constants.cornersize, Constants.cornersize, Constants.cornersize + 5);

    }

}







