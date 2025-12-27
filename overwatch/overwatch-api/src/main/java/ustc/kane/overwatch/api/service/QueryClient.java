package ustc.kane.overwatch.api.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ustc.kane.overwatch.common.data.Record;

import java.util.List;

@FeignClient(name = "overwatch-provider")
public interface QueryClient {

    /**
     * 查询历史记录
     * @param name
     * @param start
     * @param end
     * @return
     */
    @GetMapping("/query")
    List<Record> query(@RequestParam("name") String name, 
                       @RequestParam("start") Long start, 
                       @RequestParam("end") Long end);

    /**
     * 查询在线客户端
     * @return
     */
    @GetMapping("/query/online")
    List<Record> getOnlineClients();

    /**
     * 分页查询
     * @param name
     * @param page
     * @param size
     * @return
     */
    @GetMapping("/query/page")
    Object queryPage(@RequestParam("name") String name, 
                     @RequestParam("page") int page, 
                     @RequestParam("size") int size);
}
