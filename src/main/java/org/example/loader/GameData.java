package org.example.loader;

import org.example.model.Item;
import org.example.model.Room;

import java.util.List;

public class GameData {

    private String playerStartRoom;
    private List<Room> rooms;
    private List<Item> items;

    public GameData() {
    }

    public String getPlayerStartRoom() {
        return playerStartRoom;
    }

    public List<Room> getRooms() {
        return rooms;
    }

    public List<Item> getItems() {
        return items;
    }
}