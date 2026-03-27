package org.example.command;

import org.example.engine.GameState;
import org.example.model.Room;

public class TakeCommand implements Command {

    @Override
    public void execute(GameState state, String[] args) {
        if (args.length == 0) {
            System.out.println("Take what?");
            return;
        }

        String itemName = args[0];
        Room room = state.getCurrentRoom();

        if (room.getItems() != null && room.getItems().contains(itemName)) {
            room.getItems().remove(itemName);
            state.getPlayer().addItem(itemName);
            System.out.println("You picked up: " + itemName);
        } else {
            System.out.println("That item is not here.");
        }
    }
}