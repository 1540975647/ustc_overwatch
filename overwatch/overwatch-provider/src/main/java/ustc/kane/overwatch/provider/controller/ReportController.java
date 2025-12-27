package ustc.kane.overwatch.provider.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import ustc.kane.overwatch.common.data.Record;
import ustc.kane.overwatch.provider.service.RecordService;

@RestController
public class ReportController {

    @Autowired
    private RecordService recordService;

    /**
     * 上报数据
     * @param record
     */
    @PostMapping("/report")
    public void report(@RequestBody Record record) {
        recordService.saveReport(record);
    }
}
