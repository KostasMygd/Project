package org.example.command;

import org.example.engine.GameState;
import org.example.model.Item;
import org.example.model.Room;

public class TakeCommand implements Command {

    @Override
    public void execute(GameState state, String[] args) {
        if (args.length == 0) {
            System.out.println("Take what?");
            return;
        }

        String targetName = args[0].toLowerCase();
        Room room = state.getCurrentRoom();

        if (room.getItems() != null) {
            // Ψάχνουμε μέσα στα ID των αντικειμένων του δωματίου
            for (String itemId : room.getItems()) {
                // Παίρνουμε το πλήρες αντικείμενο (Item) από το GameState
                Item item = state.getItems().get(itemId);

                // Ελέγχουμε αν το ΟΝΟΜΑ του ταιριάζει με αυτό που έγραψε ο παίκτης
                if (item != null && item.getName().equalsIgnoreCase(targetName)) {
                    // Το βρήκαμε! Αφαιρούμε το ID από το δωμάτιο
                    room.getItems().remove(itemId);
                    // Προσθέτουμε το ID στο inventory του παίκτη
                    state.getPlayer().addItem(itemId);

                    System.out.println("You picked up: " + item.getName());
                    return; // Σταματάμε εδώ, όλα πήγαν καλά
                }
            }
        }

        System.out.println("That item is not here.");
    }
}