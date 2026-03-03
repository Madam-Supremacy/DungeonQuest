package supremacy.dungeon.command;

import supremacy.dungeon.protocol.Request;
import supremacy.dungeon.protocol.Response;
import supremacy.dungeon.world.Dungeon;
import supremacy.dungeon.world.Player;

public class InvalidCommand implements Command {

    @Override
    public Response execute(Player player, Dungeon dungeon, Request request) {
        return new Response("Invalid command: " + request.getCommand());
    }

    @Override
    public String getName() {
        return "invalid";
    }

    @Override
    public String getDescription() {
        return "Handles unknown commands.";
    }

    @Override
    public String getUsage() {
        return "N/A";
    }
}