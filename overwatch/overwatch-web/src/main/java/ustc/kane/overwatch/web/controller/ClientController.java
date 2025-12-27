package ustc.kane.overwatch.web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ustc.kane.overwatch.api.service.QueryClient;
import ustc.kane.overwatch.common.data.Record;

import java.util.List;

@RestController
public class ClientController {

    @Autowired
    private QueryClient queryClient;

    /**
     * 获取在线客户端列表
     * @return
     */
    @GetMapping("/clients")
    public List<Record> getClients() {
        return queryClient.getOnlineClients();
    }

    /**
     * 获取客户端历史记录
     * @param name
     * @param start
     * @param end
     * @return
     */
    @GetMapping("/client")
    public List<Record> getClientHistory(@RequestParam String name,
                                         @RequestParam(required = false, defaultValue = "0") Long start,
                                         @RequestParam(required = false, defaultValue = "9999999999999") Long end) {
        return queryClient.query(name, start, end);
    }

    /**
     * 分页获取客户端历史记录
     * @param name
     * @param page
     * @param size
     * @return
     */
    @GetMapping("/client/page")
    public Object getClientHistoryPage(@RequestParam String name,
                                       @RequestParam(defaultValue = "1") int page,
                                       @RequestParam(defaultValue = "10") int size) {
        return queryClient.queryPage(name, page, size);
    }
}
