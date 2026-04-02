package org.example.command;

import org.example.engine.GameState;
import org.example.model.Item;
import org.example.model.Room;

public class LookCommand implements Command {

    @Override
    public void execute(GameState state, String[] args) {
        Room room = state.getCurrentRoom();

        System.out.println(room.getDescription());

        // Αν υπάρχουν αντικείμενα στο δωμάτιο, τα τυπώνουμε όμορφα
        if (room.getItems() != null && !room.getItems().isEmpty()) {
            System.out.print("You see: ");
            for (String itemId : room.getItems()) {
                Item item = state.getItems().get(itemId);
                if (item != null) {
                    System.out.print(item.getName() + " ");
                }
            }
            System.out.println(); // Αλλαγή γραμμής στο τέλος
        }
    }
}