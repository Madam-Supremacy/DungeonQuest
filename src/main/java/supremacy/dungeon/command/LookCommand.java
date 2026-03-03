package supremacy.dungeon.command;

import supremacy.dungeon.protocol.Request;
import supremacy.dungeon.protocol.Response;
import supremacy.dungeon.world.Dungeon;
import supremacy.dungeon.world.Player;
import supremacy.dungeon.world.Room;

public class LookCommand implements Command {

    @Override
    public Response execute(Player player, Dungeon dungeon, Request request) {
        Room current = player.getCurrentRoom();
        StringBuilder sb = new StringBuilder();
        sb.append("You are in ").append(current.getName()).append(".\n");
        sb.append(current.getDescription()).append("\n");

        if (current.getItems().isEmpty()) {
            sb.append("No items here.\n");
        } else {
            sb.append("Items: ");
            current.getItems().forEach(item -> sb.append(item.getName()).append(", "));
            sb.setLength(sb.length() - 2); // remove trailing comma
            sb.append("\n");
        }

        if (current.getMonsters().isEmpty()) {
            sb.append("No monsters here.\n");
        } else {
            sb.append("Monsters: ");
            current.getMonsters().forEach(monster -> sb.append(monster.getName()).append(", "));
            sb.setLength(sb.length() - 2);
            sb.append("\n");
        }

        return new Response(sb.toString());
    }

    @Override
    public String getName() {
        return "look";
    }

    @Override
    public String getDescription() {
        return "Look around the current room.";
    }

    @Override
    public String getUsage() {
        return "look";
    }
}