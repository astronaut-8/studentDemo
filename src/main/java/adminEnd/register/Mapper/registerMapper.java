package adminEnd.register.Mapper;

import org.apache.ibatis.annotations.Param;

public interface registerMapper {

    //根据账号查找有无对应管理员
    String[] selectAdminByAcc(@Param("admAcc")String admAcc);

    //根据密匙查找有无对应未使用密匙
   String[] selectAdminKey(@Param("admKey")String admKey);

    //注册管理员身份
    void   insertAdmin(
           @Param("admAcc")String admAcc ,
           @Param("admPassword")String admPassword ,
           @Param("admKey")String admKey ,
           @Param("admName")String admName ,
           @Param("admAge")String admAge ,
           @Param("admSex")String admSex ,
           @Param("admCollege")String admCollege ,
           @Param("admDirection")String admDirection ,
           @Param("admJob")String admJob
    );

    //刷新注册用密匙使用情况
    void updateAdminKey(@Param("admKey")String admKey);

}
