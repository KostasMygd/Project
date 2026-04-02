package org.example.command;

import org.example.engine.GameState;
import org.example.model.Exit;
import org.example.model.Room;

import java.util.Map;

public class GoCommand implements Command {

    @Override
    public void execute(GameState state, String[] args) {
        if (args.length == 0) {
            System.out.println("Go where?");
            return;
        }

        String direction = args[0].toLowerCase();
        Room currentRoom = state.getCurrentRoom();

        // Πλέον παίρνουμε Map<String, Exit> αντί για String
        Map<String, Exit> exits = currentRoom.getExits();

        if (exits != null && exits.containsKey(direction)) {
            Exit exit = exits.get(direction);

            // Η νέα μας μαγεία: Ελέγχουμε αν είναι κλειδωμένη!
            if (exit.isLocked()) {
                System.out.println("The door to the " + direction + " is locked!");
            } else {
                // Προσοχή: Τώρα παίρνουμε το ID από το getTargetRoomId()
                state.getPlayer().setCurrentRoom(exit.getTargetRoomId());
                System.out.println("You moved " + direction + ".");

                // Τυπώνουμε την περιγραφή του νέου δωματίου
                System.out.println(state.getCurrentRoom().getDescription());
            }
        } else {
            System.out.println("You cannot go that way.");
        }
    }
}