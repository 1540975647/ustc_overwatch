package ustc.kane.overwatch.provider.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ustc.kane.overwatch.common.data.Record;
import ustc.kane.overwatch.provider.mapper.RecordMapper;
import ustc.kane.overwatch.provider.service.RecordService;

import java.util.List;

@Service
public class RecordServiceImpl extends ServiceImpl<RecordMapper, Record> implements RecordService {

    @Autowired
    private RecordMapper recordMapper;

    /**
     * 查询历史记录
     * @param name
     * @param start
     * @param end
     * @return
     */
    @Override
    public List<Record> queryRecords(String name, Long start, Long end) {
        QueryWrapper<Record> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("name", name)
                .ge("timestamp", start)
                .le("timestamp", end)
                .orderByDesc("timestamp");
        return recordMapper.selectList(queryWrapper);
    }

    /**
     * 获取最新记录（在线客户端）
     * @return
     */
    @Override
    public List<Record> getLatestRecords() {
        return recordMapper.selectLatestRecords();
    }

    /**
     * 分页查询
     * @param name
     * @param page
     * @param size
     * @return
     */
    @Override
    public Page<Record> queryPage(String name, int page, int size) {
        Page<Record> pageParam = new Page<>(page, size);
        QueryWrapper<Record> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("name", name).orderByDesc("timestamp");
        return recordMapper.selectPage(pageParam, queryWrapper);
    }

    /**
     * 保存上报数据
     * @param record
     */
    @Override
    public void saveReport(Record record) {
        if (record != null) {
            this.save(record);
            System.out.println("Received report from " + record.getName());
        }
    }
}
