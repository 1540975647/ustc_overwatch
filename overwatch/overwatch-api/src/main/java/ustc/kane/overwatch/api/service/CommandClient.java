package ustc.kane.overwatch.api.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import ustc.kane.overwatch.common.data.Command;

import java.util.List;

@FeignClient(name = "overwatch-provider")
public interface CommandClient {

    /**
     * 发送命令
     * @param clientName
     * @param command
     * @return
     */
    @PostMapping("/command/send")
    String sendCommand(@RequestParam("clientName") String clientName, @RequestBody Command command);

    /**
     * 获取待执行命令
     * @param clientName
     * @return
     */
    @GetMapping("/command/pending")
    List<Command> getPendingCommands(@RequestParam("clientName") String clientName);
}
