package adminEnd.login.Mapper;

import org.apache.ibatis.annotations.Param;

public interface login {
    // select寻找管理员对象
    adminEnd.login.entity.basicAdmin admSelect(@Param("admAcc")String admAcc,@Param("admPassword")String admPassword);
    // 跟新账户的token信息
    void tokenUpdate(@Param("admToken")String admToken,@Param("admAcc")String admAcc);
}
