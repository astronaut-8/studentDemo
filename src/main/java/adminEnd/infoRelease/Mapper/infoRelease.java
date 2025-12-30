package adminEnd.infoRelease.Mapper;
import adminEnd.infoRelease.entity.*;
import org.apache.ibatis.annotations.Param;

public interface infoRelease {
    int[] requiredId(reqAmand requestAmand);
    void addMsg(@Param("msgId")int msgId,@Param("msgInfo")String msgInfo);
    String[] searchToken(@Param("admToken")String admToken);
}
