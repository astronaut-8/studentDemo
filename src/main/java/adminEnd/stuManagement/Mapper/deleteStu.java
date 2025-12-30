package adminEnd.stuManagement.Mapper;

import org.apache.ibatis.annotations.Param;

public interface deleteStu {
    int deleteStudent(@Param("stuAcc")String stuAcc);
}
