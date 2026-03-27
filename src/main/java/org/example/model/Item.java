package org.example.model;

public class Item {

    private String id;
    private String name;
    private String description;

    public Item() {
        // για Jackson
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }
}