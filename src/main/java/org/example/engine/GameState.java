package org.example.engine;

import org.example.model.Item;
import org.example.model.Player;
import org.example.model.Room;

import java.util.Map;

public class GameState {

    private Map<String, Room> rooms;
    private Map<String, Item> items;
    private Player player;

    public GameState(Map<String, Room> rooms, Map<String, Item> items, Player player) {
        this.rooms = rooms;
        this.items = items;
        this.player = player;
    }

    public Map<String, Room> getRooms() {
        return rooms;
    }

    public Map<String, Item> getItems() {
        return items;
    }

    public Player getPlayer() {
        return player;
    }

    public Room getCurrentRoom() {
        return rooms.get(player.getCurrentRoom());
    }
}