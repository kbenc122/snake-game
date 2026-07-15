package org.example.thesiswork.util;

import java.util.prefs.Preferences;

public class Highscore {

    private static final Preferences preferences = Preferences.userNodeForPackage(Highscore.class);

    public Highscore() {
    }

    public static int getHighScore(GameMode mode)
    {
        return preferences.getInt(mode.name(),0);
    }

    public static void saveHighScore(GameMode mode, int score)
    {
        int currentHighscore = getHighScore(mode);

        if(score > currentHighscore)
        {
            preferences.putInt(mode.name(),score);
        }
    }
}
