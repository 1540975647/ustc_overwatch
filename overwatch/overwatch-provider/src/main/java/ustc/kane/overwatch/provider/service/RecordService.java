package ustc.kane.overwatch.provider.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import ustc.kane.overwatch.common.data.Record;

import java.util.List;

public interface RecordService extends IService<Record> {

    /**
     * 查询历史记录
     * @param name
     * @param start
     * @param end
     * @return
     */
    List<Record> queryRecords(String name, Long start, Long end);

    /**
     * 获取最新记录（在线客户端）
     * @return
     */
    List<Record> getLatestRecords();
    
    /**
     * 分页查询
     * @param name
     * @param page
     * @param size
     * @return
     */
    Page<Record> queryPage(String name, int page, int size);
    
    /**
     * 保存上报数据
     * @param record
     */
    void saveReport(Record record);
}
