package org.example.command;

import org.example.engine.GameState;
import org.example.model.Room;

public class LookCommand implements Command {

    @Override
    public void execute(GameState state, String[] args) {
        Room room = state.getCurrentRoom();

        System.out.println(room.getDescription());

        if (room.getItems() != null && !room.getItems().isEmpty()) {
            System.out.println("You see: " + room.getItems());
        }
    }
}