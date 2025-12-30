package adminEnd.stuManagement.Mapper;
import adminEnd.stuManagement.entity.*;
import org.apache.ibatis.annotations.Param;

public interface studentRegister {
    void addStu(registerStu temp);
    int[] selectStuAcc(@Param("stuAcc")String stuAcc);
}
