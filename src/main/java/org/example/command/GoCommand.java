package org.example.command;

import org.example.engine.GameState;
import org.example.model.Room;

public class GoCommand implements Command {

    @Override
    public void execute(GameState state, String[] args) {
        if (args.length == 0) {
            System.out.println("Go where?");
            return;
        }

        String direction = args[0];
        Room currentRoom = state.getCurrentRoom();

        if (currentRoom.getExits() != null && currentRoom.getExits().containsKey(direction)) {
            String nextRoomId = currentRoom.getExits().get(direction);
            state.getPlayer().setCurrentRoom(nextRoomId);
            System.out.println("You moved " + direction + ".");
            System.out.println(state.getCurrentRoom().getDescription());
        } else {
            System.out.println("You cannot go that way.");
        }
    }
}