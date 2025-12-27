package ustc.kane.overwatch.provider.service;

import ustc.kane.overwatch.common.data.Command;

import java.util.List;

public interface CommandService {
    
    /**
     * 命令排队
     * @param clientName
     * @param command
     */
    void queueCommand(String clientName, Command command);
    
    /**
     * 获取待执行命令
     * @param clientName
     * @return
     */
    List<Command> getPendingCommands(String clientName);
}
