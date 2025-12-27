package ustc.kane.overwatch.provider.service.impl;

import org.springframework.stereotype.Service;
import ustc.kane.overwatch.common.data.Command;
import ustc.kane.overwatch.provider.service.CommandService;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

@Service
public class CommandServiceImpl implements CommandService {

    // Key: Client Name, Value: Queue of Commands
    private final Map<String, Queue<Command>> commandQueue = new ConcurrentHashMap<>();

    /**
     * 命令排队
     * @param clientName
     * @param command
     */
    @Override
    public void queueCommand(String clientName, Command command) {
        commandQueue.computeIfAbsent(clientName, k -> new ConcurrentLinkedQueue<>()).add(command);
    }

    /**
     * 获取待执行命令
     * @param clientName
     * @return
     */
    @Override
    public List<Command> getPendingCommands(String clientName) {
        Queue<Command> queue = commandQueue.get(clientName);
        if (queue == null || queue.isEmpty()) {
            return Collections.emptyList();
        }
        List<Command> pending = new ArrayList<>();
        Command cmd;
        while ((cmd = queue.poll()) != null) {
            pending.add(cmd);
        }
        return pending;
    }
}
