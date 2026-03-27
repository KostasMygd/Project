package org.example.loader;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.engine.GameState;
import org.example.model.Item;
import org.example.model.Player;
import org.example.model.Room;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

public class GameLoader {

    public static GameState loadGame(String filePath) {
        try {
            ObjectMapper mapper = new ObjectMapper();

            InputStream inputStream = GameLoader.class.getClassLoader().getResourceAsStream(filePath);

            if (inputStream == null) {
                System.out.println("Could not find file: " + filePath);
                return null;
            }

            GameData data = mapper.readValue(inputStream, GameData.class);

            Map<String, Room> roomMap = new HashMap<>();
            for (Room room : data.getRooms()) {
                roomMap.put(room.getId(), room);
            }

            Map<String, Item> itemMap = new HashMap<>();
            for (Item item : data.getItems()) {
                itemMap.put(item.getId(), item);
            }

            Player player = new Player();
            player.setCurrentRoom(data.getPlayerStartRoom());

            return new GameState(roomMap, itemMap, player);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}