package adminEnd.stuManagement.Mapper;
import adminEnd.stuManagement.entity.checkEntity;
import org.apache.ibatis.annotations.Param;

import java.util.ArrayList;

public interface checkInfo {
    ArrayList<checkEntity> selectNew();
    checkEntity selectOld(@Param("stuAcc")String stuAcc);
    checkEntity getOld(@Param("stuAlterAcc")String stuAlterAcc);
    int updateCheckedInfo(checkEntity temp);
    int deleteInfoRequest(@Param("stuAlterAcc")String stuAlterAcc);
    void updatePass(@Param("stuAcc")String stuAcc);
}
