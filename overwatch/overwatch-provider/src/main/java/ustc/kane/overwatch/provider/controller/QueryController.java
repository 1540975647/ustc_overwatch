package ustc.kane.overwatch.provider.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ustc.kane.overwatch.common.data.Record;
import ustc.kane.overwatch.provider.service.RecordService;

import java.util.List;

@RestController
public class QueryController {

    @Autowired
    private RecordService recordService;

    /**
     * 查询历史记录
     * @param name
     * @param start
     * @param end
     * @return
     */
    @GetMapping("/query")
    public List<Record> query(@RequestParam("name") String name,
                              @RequestParam("start") Long start,
                              @RequestParam("end") Long end) {
        return recordService.queryRecords(name, start, end);
    }

    /**
     * 查询在线客户端
     * @return
     */
    @GetMapping("/query/online")
    public List<Record> getOnlineClients() {
        return recordService.getLatestRecords();
    }

    /**
     * 分页查询
     * @param name
     * @param page
     * @param size
     * @return
     */
    @GetMapping("/query/page")
    public Page<Record> queryPage(
            @RequestParam("name") String name,
            @RequestParam(value = "page", defaultValue = "1") int page,
            @RequestParam(value = "size", defaultValue = "10") int size) {
        return recordService.queryPage(name, page, size);
    }
}
