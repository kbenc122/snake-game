package org.example.thesiswork.game.Items;

import javafx.scene.image.Image;
import org.example.thesiswork.game.Directions;
import org.example.thesiswork.game.Images.Images;
import org.example.thesiswork.game.Sounds.Sounds;
import org.example.thesiswork.ui.UI;
import org.example.thesiswork.util.Constants;

import java.util.List;
import java.util.Objects;

public class Projectile extends Unit{

    public Directions identifier;
    public Projectile(int x, int y) {
        super(x,y);
    }

    @Override
    public void draw(UI ui) {
        Image image = null;
        if(this.identifier == Directions.left)
        {image = Images.projectile_left;}
        else if(this.identifier == Directions.right)
        {image = Images.projectile_right;}
        else if(this.identifier == Directions.up)
        {image = Images.projectile_upper;}
        else if(this.identifier == Directions.down)
        {image = Images.projectile_lower;}

        ui.getGc().drawImage(image,this.x * Constants.cornersize, this.y * Constants.cornersize, Constants.cornersize, Constants.cornersize);
    }

    public Directions getIdentifier() {
        return identifier;
    }

    public void setIdentifier(Directions identifier) {
        this.identifier = identifier;
    }

    public static void move(List<Projectile> projectiles )
    {

        for (Projectile projectile : projectiles) {
            if(Objects.equals(projectile.getIdentifier(),Directions.left))
            {
                if(projectile.x == 0)
                {
                    Sounds.playCannonSound();
                }
                projectile.x += 1;
            }
            else if(Objects.equals(projectile.getIdentifier(), Directions.right))
            {
                if(projectile.x == Constants.width - 1)
                {
                    Sounds.playCannonSound();
                }
                projectile.x -= 1;
            }
            else if(Objects.equals(projectile.getIdentifier(), Directions.up))
            {
                if(projectile.y == 0)
                {
                    Sounds.playCannonSound();
                }
                projectile.y += 1;
            }
            else if(Objects.equals(projectile.getIdentifier(), Directions.down))
            {
                if(projectile.y == Constants.height - 1)
                {
                    Sounds.playCannonSound();
                }
                projectile.y -= 1;
            }



        }
    }

}
