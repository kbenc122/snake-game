package org.example.thesiswork.game.Maps;

import org.example.thesiswork.game.Items.Cannon;
import org.example.thesiswork.game.Items.Obstacles;
import org.example.thesiswork.util.Position;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class GenerateMap {

    public static List<Obstacles> generateObstacles(String[] map, Set<Position> occupied)
    {
        Random random = new Random();
        String[] bushTypes = {"bush1","bush2","bush3","bush4"};
        String[] stoneTypes = {"stone1","stone2","stone3","stone4"};

        List<Obstacles> obstacles = new ArrayList<>();
        for( int y = 0; y < map.length; y++)
        {
            for(int x = 0; x < map[y].length(); x++)
            {
                if(map[y].charAt(x) == 'Q')
                {
                    obstacles.add(new Obstacles(x,y,bushTypes[random.nextInt(bushTypes.length)]));

                }
                else if(map[y].charAt(x) == 'S')
                {
                    obstacles.add(new Obstacles(x,y,stoneTypes[random.nextInt(stoneTypes.length)]));
                }
                else if(map[y].charAt(x) == '#' && !(occupied.contains(new Position(x,y))))
                {
                    obstacles.add(new Obstacles(x,y,"mossy_stone"));
                }
            }
        }
        return obstacles;
    }
    public static List<Cannon> generateCannons(String[] map)
    {
        List<Cannon> cannons = new ArrayList<>();
        for( int y = 0; y < map.length; y++)
        {
            for(int x = 0; x < map[y].length(); x++)
            {
                if(map[y].charAt(x) == 'o')
                {
                    cannons.add(new Cannon(x,y));
                }
            }
        }
        return cannons;
    }


}
