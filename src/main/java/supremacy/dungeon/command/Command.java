package supremacy.dungeon.command;

import supremacy.dungeon.protocol.Request;
import supremacy.dungeon.protocol.Response;
import supremacy.dungeon.world.Dungeon;
import supremacy.dungeon.world.Player;

public interface Command {
    /**
     * Executes the command using the player, dungeon, and request provided.
     *
     * @param player  the player executing the command
     * @param dungeon the current dungeon
     * @param request the parsed client request
     * @return a Response object containing the result of the command
     */
    Response execute(Player player, Dungeon dungeon, Request request);

    String getName();

    String getDescription();

    String getUsage();
}