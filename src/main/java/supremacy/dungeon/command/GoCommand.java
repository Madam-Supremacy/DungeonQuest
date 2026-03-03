package supremacy.dungeon.command;

import supremacy.dungeon.protocol.Request;
import supremacy.dungeon.protocol.Response;
import supremacy.dungeon.world.Dungeon;
import supremacy.dungeon.world.Player;
import supremacy.dungeon.world.Room;

public class GoCommand implements Command {

    @Override
    public Response execute(Player player, Dungeon dungeon, Request request) {
        String direction = request.getArgs(); // e.g., "north", "east"

        Room nextRoom = player.getCurrentRoom().getExit(direction);
        if (nextRoom == null) {
            return new Response("You can't go " + direction + "!");
        }

        player.setCurrentRoom(nextRoom);
        return new Response("You move " + direction + " to " + nextRoom.getName());
    }

    @Override
    public String getName() {
        return "go";
    }

    @Override
    public String getDescription() {
        return "Move the player in a direction.";
    }

    @Override
    public String getUsage() {
        return "go <direction>";
    }
}