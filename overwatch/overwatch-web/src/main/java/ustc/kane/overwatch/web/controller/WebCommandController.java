package ustc.kane.overwatch.web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ustc.kane.overwatch.api.service.CommandClient;
import ustc.kane.overwatch.common.data.Command;

@RestController
@RequestMapping("/control")
public class WebCommandController {

    @Autowired
    private CommandClient commandClient;

    /**
     * 发送命令
     * @param clientName
     * @param command
     * @return
     */
    @PostMapping("/send")
    public String sendCommand(@RequestParam String clientName, @RequestBody Command command) {
        return commandClient.sendCommand(clientName, command);
    }
}
