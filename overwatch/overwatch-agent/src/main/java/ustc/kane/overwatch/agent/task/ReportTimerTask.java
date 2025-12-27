package ustc.kane.overwatch.agent.task;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import ustc.kane.overwatch.agent.utils.Utils;
import ustc.kane.overwatch.api.service.ReportClient;
import ustc.kane.overwatch.common.data.Record;

import javax.annotation.PostConstruct;

@Component
public class ReportTimerTask {

    @Autowired
    private ReportClient reportClient;

    private String clientName;

    /**
     * 初始化任务，生成客户端名称
     */
    @PostConstruct
    public void init() {
        this.clientName = Utils.genRandomName();
    }

    /**
     * 获取客户端名称
     * @return
     */
    public String getClientName() {
        return clientName;
    }

    /**
     * 定时上报监控数据
     */
    @Scheduled(fixedRate = 1000)
    public void report() {
        Record record = new Record();
        record.setName(clientName);
        record.setAvgload(Utils.getAvgLoad());
        record.setOs(Utils.getOs());
        record.setCpunum(Utils.getCpuNum());
        record.setTimestamp(System.currentTimeMillis());

        try {
            reportClient.report(record);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
