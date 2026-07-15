package org.example.thesiswork.game.Sounds;

import javafx.scene.media.AudioClip;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

public class Sounds {

    private static final AudioClip eatSound =
            new AudioClip(Sounds.class.getResource("/org/example/thesiswork/sounds/pickup.wav")
                    .toExternalForm());

    private static final AudioClip cannonSound =
            new AudioClip(Sounds.class.getResource("/org/example/thesiswork/sounds/cannon_shoot.wav")
                    .toExternalForm());
    private static final AudioClip gameOverSound =
            new AudioClip(Sounds.class.getResource("/org/example/thesiswork/sounds/game_over_sound.wav").toExternalForm());

    private static final AudioClip clickSound =
            new AudioClip(Sounds.class.getResource("/org/example/thesiswork/sounds/click_sound.mp3").toExternalForm());

    private static final AudioClip collisionSound =
            new AudioClip(Sounds.class.getResource("/org/example/thesiswork/sounds/collision_sound.wav").toExternalForm());

    private static final MediaPlayer backgroundMusic =
            new MediaPlayer(new Media(Sounds.class.getResource("/org/example/thesiswork/sounds/background_music.wav").toExternalForm()));

    static {
        backgroundMusic.setCycleCount(MediaPlayer.INDEFINITE);
        backgroundMusic.setVolume(0.05);
        eatSound.setVolume(0.2);
        cannonSound.setVolume(0.05);
        gameOverSound.setVolume(0.9);
        clickSound.setVolume(0.5);
        collisionSound.setVolume(0.3);
    }

    public static void playEatSound(){eatSound.play();}
    public static void playCannonSound(){cannonSound.play();}
    public static void playGameOverSound(){gameOverSound.play();}
    public static void playBackgroundMusic(){backgroundMusic.play();};
    public static void stopBackgroundMusic(){backgroundMusic.stop();}
    public static void pauseBackgroundMusic(){backgroundMusic.pause();}
    public static void playClickSound(){clickSound.play();}
    public static void playCollisionSound(){collisionSound.play();}

}
