package supremacy.dungeon.command;

import supremacy.dungeon.protocol.Request;
import supremacy.dungeon.protocol.Response;
import supremacy.dungeon.world.Dungeon;
import supremacy.dungeon.world.Player;
import supremacy.dungeon.world.Monster;
import supremacy.dungeon.world.Room;

public class AttackCommand implements Command {

    @Override
    public Response execute(Player player, Dungeon dungeon, Request request) {
        String targetName = request.getArgs();
        Room current = player.getCurrentRoom();

        Monster target = current.getMonsters().stream()
                .filter(m -> m.getName().equalsIgnoreCase(targetName))
                .findFirst()
                .orElse(null);

        if (target == null) {
            return new Response("No such monster here: " + targetName);
        }

        // Deal damage
        target.takeDamage(player.getAttack());

        String result = "You attack " + target.getName() + " for " + player.getAttack() + " damage.\n";

        if (target.isDead()) {
            current.getMonsters().remove(target);
            result += target.getName() + " is defeated!";
        }

        return new Response(result); // ✅ wrap in Response
    }

    @Override
    public String getName() {
        return "attack";
    }

    @Override
    public String getDescription() {
        return "Attack a monster in the room.";
    }

    @Override
    public String getUsage() {
        return "attack <monster_name>";
    }
}