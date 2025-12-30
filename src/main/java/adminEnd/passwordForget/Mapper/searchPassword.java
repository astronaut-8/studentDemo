package adminEnd.passwordForget.Mapper;

import org.apache.ibatis.annotations.Param;

public interface searchPassword {
    String[] findPassword(@Param("admAcc")String admAcc,@Param("admName")String admName,@Param("admKey")String admKey);
}
