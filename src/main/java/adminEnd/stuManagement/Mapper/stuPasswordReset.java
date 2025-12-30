package adminEnd.stuManagement.Mapper;

import org.apache.ibatis.annotations.Param;


public interface stuPasswordReset {
    int reset(@Param("stuAcc")String stuAcc);
}