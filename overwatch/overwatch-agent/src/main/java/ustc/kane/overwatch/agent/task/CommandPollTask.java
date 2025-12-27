package ustc.kane.overwatch.agent.task;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import ustc.kane.overwatch.agent.utils.Utils;
import ustc.kane.overwatch.api.service.CommandClient;
import ustc.kane.overwatch.common.data.Command;

import java.util.List;

@Component
public class CommandPollTask {

    private static final Logger logger = LoggerFactory.getLogger(CommandPollTask.class);

    @Autowired
    private CommandClient commandClient;
    
    // We need to access the client name. Hardcoding or getting from ReportTimerTask is tricky.
    // Ideally, ClientName should be a singleton bean or stored in a shared context.
    // For this simple version, we'll re-generate/store it in a static way or use Utils if possible.
    // But Utils generates random. Let's make ReportTimerTask export the name.
    
    @Autowired
    private ReportTimerTask reportTimerTask;

    /**
     * 定时轮询命令
     */
    @Scheduled(fixedRate = 3000) // Poll every 3 seconds
    public void pollCommands() {
        String clientName = reportTimerTask.getClientName();
        if (clientName == null) return;

        try {
            List<Command> commands = commandClient.getPendingCommands(clientName);
            for (Command cmd : commands) {
                processCommand(cmd);
            }
        } catch (Exception e) {
            logger.error("Failed to poll commands", e);
        }
    }

    /**
     * 处理命令
     * @param cmd
     */
    private void processCommand(Command cmd) {
        logger.info("Received command: {}", cmd);
        // Type 1: Restart, Type 2: Config Update
        if (cmd.getType() == 1) {
            logger.info("EXECUTING REMOTE RESTART...");
            // Simulate restart
        } else if (cmd.getType() == 2) {
            logger.info("EXECUTING CONFIG UPDATE: {}", cmd.getContents());
            // Simulate config update
        }
    }
}
