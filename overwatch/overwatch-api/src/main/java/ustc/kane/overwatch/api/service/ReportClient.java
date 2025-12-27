package ustc.kane.overwatch.api.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import ustc.kane.overwatch.common.data.Record;

@FeignClient(name = "overwatch-provider")
public interface ReportClient {

    /**
     * 上报数据
     * @param record
     */
    @PostMapping("/report")
    void report(@RequestBody Record record);
}
