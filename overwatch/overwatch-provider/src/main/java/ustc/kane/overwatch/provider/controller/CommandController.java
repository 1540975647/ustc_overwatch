package ustc.kane.overwatch.provider.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ustc.kane.overwatch.common.data.Command;
import ustc.kane.overwatch.provider.service.CommandService;

import java.util.List;

@RestController
@RequestMapping("/command")
public class CommandController {

    @Autowired
    private CommandService commandService;

    /**
     * 发送命令
     * @param clientName
     * @param command
     * @return
     */
    @PostMapping("/send")
    public String sendCommand(@RequestParam String clientName, @RequestBody Command command) {
        commandService.queueCommand(clientName, command);
        return "Command queued for " + clientName;
    }

    /**
     * 获取待执行命令
     * @param clientName
     * @return
     */
    @GetMapping("/pending")
    public List<Command> getPendingCommands(@RequestParam String clientName) {
        return commandService.getPendingCommands(clientName);
    }
}
