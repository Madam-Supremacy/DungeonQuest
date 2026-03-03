package supremacy.dungeon.world;

import java.util.HashMap;
import java.util.Map;

public class Dungeon {

    private final Map<String, Room> rooms = new HashMap<>();
    private Room currentRoom;

    public Dungeon() {
        setupRooms();
    }

    private void setupRooms() {
        // Create rooms
        Room entranceHall = new Room("Entrance Hall", "You are in a grand entrance hall.");
        Room armory = new Room("Armory", "The armory is full of old weapons.");
        Room treasureRoom = new Room("Treasure Room", "Glittering gold and jewels sparkle here.");

        // Set exits
        entranceHall.setExit("north", armory);
        armory.setExit("south", entranceHall);
        armory.setExit("east", treasureRoom);
        treasureRoom.setExit("west", armory);

        // Add items
        armory.addItem(new Item("Sword", "A rusty but sharp sword"));
        treasureRoom.addItem(new Item("Gold Coin", "A shiny gold coin"));

        // Add monsters
        armory.addMonster(new Monster("Goblin", 30, 5)); // 30 health, 5 attack
        treasureRoom.addMonster(new Monster("Dragon", 200, 50)); // 200 health, 50 attack

        // Add rooms to map
        rooms.put("Entrance Hall", entranceHall);
        rooms.put("Armory", armory);
        rooms.put("Treasure Room", treasureRoom);

        // Set starting room
        currentRoom = entranceHall;
    }

    public Room getCurrentRoom() {
        return currentRoom;
    }

    public boolean move(String direction) {
        Room nextRoom = currentRoom.getExit(direction);
        if (nextRoom != null) {
            currentRoom = nextRoom;
            return true;
        }
        return false;
    }

    public Room getRoomByName(String name) {
        return rooms.get(name);
    }

    public Map<String, Room> getRooms() {
        return rooms;
    }
}