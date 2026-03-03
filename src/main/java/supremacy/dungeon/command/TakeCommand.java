package supremacy.dungeon.command;

import supremacy.dungeon.protocol.Request;
import supremacy.dungeon.protocol.Response;
import supremacy.dungeon.world.Dungeon;
import supremacy.dungeon.world.Player;
import supremacy.dungeon.world.Item;
import supremacy.dungeon.world.Room;

public class TakeCommand implements Command {

    @Override
    public Response execute(Player player, Dungeon dungeon, Request request) {
        String itemName = request.getArgs();
        Room current = player.getCurrentRoom();

        Item item = current.getItems().stream()
                .filter(i -> i.getName().equalsIgnoreCase(itemName))
                .findFirst()
                .orElse(null);

        if (item == null) {
            return new Response("No such item here: " + itemName);
        }

        player.getInventory().add(item);
        current.getItems().remove(item);

        return new Response("You picked up: " + item.getName());
    }

    @Override
    public String getName() {
        return "take";
    }

    @Override
    public String getDescription() {
        return "Take an item from the room.";
    }

    @Override
    public String getUsage() {
        return "take <item_name>";
    }
}