// se poio room eimaste
package org.example.model;

import java.util.ArrayList;
import java.util.List;

public class Player {

    private String currentRoom;
    private List<String> inventory = new ArrayList<>();

    public Player() {
    }

    public String getCurrentRoom() {
        return currentRoom;
    }

    public void setCurrentRoom(String currentRoom) {
        this.currentRoom = currentRoom;
    }

    public List<String> getInventory() {
        return inventory;
    }

    public void addItem(String item) {
        inventory.add(item);
    }
}