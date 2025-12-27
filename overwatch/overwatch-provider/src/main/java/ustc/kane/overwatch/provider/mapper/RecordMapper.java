package ustc.kane.overwatch.provider.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import ustc.kane.overwatch.common.data.Record;

import java.util.List;

@Mapper
public interface RecordMapper extends BaseMapper<Record> {

    /**
     * 查询最新记录（每个客户端一条）
     * @return
     */
    @Select("SELECT t1.* FROM record t1 INNER JOIN (SELECT name, MAX(timestamp) as max_ts FROM record GROUP BY name) t2 ON t1.name = t2.name AND t1.timestamp = t2.max_ts ORDER BY t1.timestamp DESC")
    List<Record> selectLatestRecords();
}
