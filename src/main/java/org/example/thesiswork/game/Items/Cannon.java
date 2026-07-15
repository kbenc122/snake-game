package org.example.thesiswork.game.Items;

import javafx.scene.image.Image;
import org.example.thesiswork.game.Directions;
import org.example.thesiswork.ui.UI;
import org.example.thesiswork.util.Constants;
import org.example.thesiswork.util.Position;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class Cannon extends Unit {

    private final Image cannon_upper = new Image(getClass().getResource("/org/example/thesiswork/Images/cannon_upper.png").toExternalForm());
    private final Image cannon_lower = new Image(getClass().getResource("/org/example/thesiswork/Images/cannon_lower.png").toExternalForm());
    private final Image cannon_right = new Image(getClass().getResource("/org/example/thesiswork/Images/cannon_right_side.png").toExternalForm());
    private final Image cannon_left = new Image(getClass().getResource("/org/example/thesiswork/Images/cannon_left_side.png").toExternalForm());


    public Cannon() {
        super(0, 0);

    }
    public Cannon(int x, int y)
    {
        super(x,y);
    }




    public static void generateProjectile(List<Projectile> projectiles, int x, int y)
    {

        if(x == 0)
        {
            Projectile projectile = new Projectile(x + 1, y);
            projectile.setIdentifier(Directions.left);
            projectiles.add(projectile);
        }
        else if(x == Constants.width - 1)
        {
            Projectile projectile = new Projectile(x - 1, y);
            projectile.setIdentifier(Directions.right);
            projectiles.add(projectile);
        }
        else if(y == 0)
        {
            Projectile projectile = new Projectile(x,y + 1);
            projectile.setIdentifier(Directions.up);
            projectiles.add(projectile);

        }
        else if(y == Constants.height -1 )
        {
            Projectile projectile = new Projectile(x, y -1);
            projectile.setIdentifier(Directions.down);
            projectiles.add(projectile);
        }

    }

    public static List<Cannon> generateCannon(Set<Position> occupied,int amount,List<Projectile> projectiles)
    {
        Random random = new Random();
        Position p;
        List<Cannon> cannons = new ArrayList<>();
        for(int i = 0 ; i<amount;i++) {

            start:
            while (true) {
                p = new Position(random.nextInt(Constants.width), random.nextInt(Constants.height));
                if ((p.x() == 0 && p.y() == 0)
                        || (p.x() == Constants.width - 1 && p.y() == 0)
                        || (p.x() == 0 && p.y() == Constants.height - 1)
                        || (p.x() == Constants.width - 1 && p.y() == Constants.height - 1)) {
                    continue start;
                }
                if (occupied.contains(new Position(p.x(), p.y()))) {
                    continue start;
                }


                if (p.x() == 0 || p.x() == Constants.width - 1 ||
                        p.y() == 0 || p.y() == Constants.height - 1) {
                    occupied.add(p);

                    for(int j = 1; j <= 5; j++)
                    {
                        if(p.x() == 0){

                            occupied.add(new Position(p.x()+ j, p.y()));
                        }
                        else if(p.x() == Constants.width - 1){

                            occupied.add(new Position(p.x() - j, p.y()));
                        }
                        else if(p.y() == 0){

                            occupied.add(new Position(p.x(), p.y() + j));
                        }
                        else {

                            occupied.add(new Position(p.x(), p.y() - j));
                        }
                    }

                    break;
                }

            }
            cannons.add(new Cannon(p.x(),p.y()));
            generateProjectile(projectiles,p.x(),p.y());
        }
        return cannons;
    }

    @Override
    public void draw(UI ui) {
        javafx.scene.paint.Paint cc = javafx.scene.paint.Paint.valueOf("red");
        ui.getGc().setFill(cc);
        if(this.y == 0)
        {
            ui.getGc().drawImage(cannon_upper,this.x * Constants.cornersize, this.y * Constants.cornersize, Constants.cornersize, Constants.cornersize);
        }
        else if(this.y == Constants.height - 1)
        {
            ui.getGc().drawImage(cannon_lower,this.x * Constants.cornersize, this.y * Constants.cornersize, Constants.cornersize, Constants.cornersize);
        }
        else if(this.x == Constants.width - 1)
        {
            ui.getGc().drawImage(cannon_right,this.x * Constants.cornersize, this.y * Constants.cornersize, Constants.cornersize, Constants.cornersize);
        }
        else if(this.x == 0)
        {
            ui.getGc().drawImage(cannon_left,this.x * Constants.cornersize, this.y * Constants.cornersize, Constants.cornersize, Constants.cornersize);
        }
        else
        {
            ui.getGc().fillRect(this.x * Constants.cornersize, this.y * Constants.cornersize, Constants.cornersize, Constants.cornersize);
        }

    }
}










