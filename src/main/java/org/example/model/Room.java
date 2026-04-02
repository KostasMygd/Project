package org.example.model;

import java.util.List;
import java.util.Map;

public class Room {

    private String id;
    private String description;

    // Η σωστή, αναβαθμισμένη μορφή των εξόδων!
    private Map<String, Exit> exits;
    private List<String> items;

    public Room() {
        // (χρειάζεται για Jackson)
    }

    public String getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public Map<String, Exit> getExits() {
        return exits;
    }

    public List<String> getItems() {
        return items;
    }
}