package supremacy.dungeon.world;

import java.util.ArrayList;
import java.util.List;

public class Player {
    private final String name;
    private int health;
    private int attack; // <- NEW: attack stat
    private Room currentRoom;
    private final List<Item> inventory;

    public Player(String name, Room startingRoom) {
        this.name = name;
        this.health = 100;
        this.attack = 10; // default attack value
        this.currentRoom = startingRoom;
        this.inventory = new ArrayList<>();
    }

    // Health-related methods
    public int getHealth() {
        return health;
    }

    public void damage(int amount) {
        health -= amount;
        if (health < 0) {
            health = 0;
        }
    }

    public boolean isAlive() {
        return health > 0;
    }

    // Attack-related methods
    public int getAttack() { // <- NEW
        return attack;
    }

    public void setAttack(int attack) { // optional setter
        this.attack = attack;
    }

    // Room-related methods
    public Room getCurrentRoom() {
        return currentRoom;
    }

    public void setCurrentRoom(Room room) {
        this.currentRoom = room;
    }

    // Inventory-related methods
    public void addItem(Item item) {
        inventory.add(item);
    }

    public List<Item> getInventory() {
        return inventory;
    }

    public boolean hasItem(String itemName) {
        return inventory.stream()
                .anyMatch(item -> item.getName().equalsIgnoreCase(itemName));
    }

    public Item removeItem(String itemName) {
        for (Item item : inventory) {
            if (item.getName().equalsIgnoreCase(itemName)) {
                inventory.remove(item);
                return item;
            }
        }
        return null;
    }

    public String getName() {
        return name;
    }
}