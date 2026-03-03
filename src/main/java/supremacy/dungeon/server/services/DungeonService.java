package supremacy.dungeon.server.services;

import java.util.HashMap;
import java.util.Map;
import supremacy.dungeon.command.*;
import supremacy.dungeon.world.Dungeon;
import supremacy.dungeon.world.Player;

public class DungeonService {

    private static final Map<String, Command> commands = new HashMap<>();
    private static final Dungeon dungeon = new Dungeon();
    private static final Player player = new Player("Hero", dungeon.getCurrentRoom());

    static {
        commands.put("go", new GoCommand());
        commands.put("look", new LookCommand());
        commands.put("attack", new AttackCommand());
        commands.put("take", new TakeCommand());
        // add more commands as needed
    }

    public static Command getCommand(String name) {
        return commands.getOrDefault(name.toLowerCase(), new InvalidCommand());
    }

    public static Dungeon getDungeon() {
        return dungeon;
    }

    public static Player getPlayer() {
        return player;
    }
}