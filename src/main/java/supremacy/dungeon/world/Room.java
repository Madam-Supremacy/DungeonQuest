package supremacy.dungeon.world;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Room {
    private String name;
    private String description;
    private Map<String, Room> exits = new HashMap<>();
    private List<Item> items = new ArrayList<>();
    private List<Monster> monsters = new ArrayList<>();

    public Room(String name, String description) {
        this.name = name;
        this.description = description;
    }

    // Room properties
    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    // Exits
    public void setExit(String direction, Room room) {
        exits.put(direction.toLowerCase(), room);
    }

    public Room getExit(String direction) {
        return exits.get(direction.toLowerCase());
    }

    public Map<String, Room> getExits() {
        return exits;
    }

    // Items
    public void addItem(Item item) {
        items.add(item);
    }

    public boolean removeItem(Item item) {
        return items.remove(item);
    }

    public List<Item> getItems() {
        return items;
    }

    // Monsters
    public void addMonster(Monster monster) {
        monsters.add(monster);
    }

    public boolean removeMonster(Monster monster) {
        return monsters.remove(monster);
    }

    public List<Monster> getMonsters() {
        return monsters;
    }
}