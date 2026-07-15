package org.example.thesiswork.game.Images;
import javafx.scene.image.Image;
import org.example.thesiswork.game.snake.Skins;

public class Images {

    private static final String path = "/org/example/thesiswork/Images/";

    //Snake
    public static Image snakeHeadLeft;
    public static Image snakeHeadRight;
    public static Image snakeHeadUp;
    public static Image snakeHeadDown;
    public static Image snakeBodyHorizontal;
    public static Image snakeBodyVertical;
    public static Image snakeTurnLeftUp;
    public static Image snakeTurnLeftDown;
    public static Image snakeTurnRightUp;
    public static Image snakeTurnRightDown ;
    public static Image snakeTailLeft ;
    public static Image snakeTailRight;
    public static Image snakeTailUp;
    public static Image snakeTailDown;

    public static void loadskin(Skins skin)
    {
        String snakePath = switch (skin)
        {
            case YELLOW -> path + "Yellow_snake/";
            case RED -> path + "Red_snake/";
            case BLUE -> path + "Blue_snake/";
        };

            snakeHeadLeft = load(snakePath + "snake_head_left.png");
            snakeHeadRight = load(snakePath + "snake_head_right.png");
            snakeHeadUp = load(snakePath + "snake_head_up.png");
            snakeHeadDown = load(snakePath + "snake_head_down.png");

            snakeBodyHorizontal = load(snakePath + "snake_body_horizontal.png");
            snakeBodyVertical = load(snakePath + "snake_body_vertical.png");

            snakeTurnLeftUp = load(snakePath + "turn_left_up.png");
            snakeTurnLeftDown = load(snakePath + "turn_left_down.png");
            snakeTurnRightUp = load(snakePath + "turn_right_up.png");
            snakeTurnRightDown = load(snakePath + "turn_right_down.png");

            snakeTailLeft = load(snakePath + "snake_tail_left.png");
            snakeTailRight = load(snakePath + "snake_tail_right.png");
            snakeTailUp = load(snakePath + "snake_tail_up.png");
            snakeTailDown = load(snakePath + "snake_tail_down.png");

    }
    //Background
    public static Image background_green = load("/org/example/thesiswork/Images/background_green.png");

    //Bushes
    public static Image bush1 = load(path + "bush1.png");
    public static Image bush2 = load(path + "bush2.png");
    public static Image bush3 = load(path +"bush3.png");
    public static Image bush4 = load(path + "bush4.png");

    //Stones
    public static Image stone1 = load(path + "big_stone1.png");
    public static Image stone2 = load(path + "big_stone2.png");
    public static Image stone3 = load(path + "big_stone3.png");
    public static Image stone4 = load(path + "big_stone4.png");
    public static Image mossy_stone= load(path + "mossy_stone.png");

    //Projectiles
    public static Image projectile_left = load(path + "projectile_left.png");
    public static Image projectile_right = load(path + "projectile_right.png");
    public static Image projectile_lower = load(path + "projectile_lower.png");
    public static Image projectile_upper = load(path + "projectile_upper.png");

    //Apple
    public static Image apple = load(path + "apple.png");

    private static Image load(String path)
    {
        return new Image(Images.class.getResource(path).toExternalForm());
    }
}
