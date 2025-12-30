package studentEnd.infoRelated.Mapper;

import org.apache.ibatis.annotations.Param;

public interface getStuMsg {
    String[] selectMessage (@Param("stuId")int stuId);
}
