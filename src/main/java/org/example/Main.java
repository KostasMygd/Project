package org.example;

import org.example.engine.GameEngine;
import org.example.engine.GameState;
import org.example.loader.GameLoader;

public class    Main {
    public static void main(String[] args) {
        GameState state = GameLoader.loadGame("game.json");

        if (state != null) {
            GameEngine engine = new GameEngine(state);
            engine.start();
        } else {
            System.out.println("Failed to load game.");
        }

        //commit a change
        System.out.println("Lets see if the commit works");
        System.out.println("commit number 2 also works ");
        System.out.println("this is guy's commit  ");
    }
}