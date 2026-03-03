package supremacy.dungeon.server;

import org.springframework.web.bind.annotation.*;
import supremacy.dungeon.command.Command;
import supremacy.dungeon.server.services.DungeonService;
import supremacy.dungeon.protocol.Request;
import supremacy.dungeon.protocol.Response;

@RestController
@RequestMapping("/api")
public class GameController {

    @PostMapping("/command")
    public Response executeCommand(@RequestBody Request request) {
        Command command = DungeonService.getCommand(request.getCommand());
        return command.execute(DungeonService.getPlayer(), DungeonService.getDungeon(), request);
    }
}