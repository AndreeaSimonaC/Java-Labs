package org.example;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public abstract class Item implements Serializable {
    private String id;
    private String title;
    private String location;

    private Map<String, Object>  properties = new HashMap<>();

    public Item(String id, String title, String location) {
        this.id = id;
        this.title = title;
        this.location = location;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Map<String, Object> getProperties() {
        return properties;
    }

    public String getLocation() {
        return location;
    }

    public void addProperties(String key, Object value) {
        properties.put(key, value);
    }

}
