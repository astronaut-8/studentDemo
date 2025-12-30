package studentEnd.infoRelated.Mapper;

import org.apache.ibatis.annotations.Param;
import studentEnd.infoRelated.entity.StuAlter;


public interface AuditUpdateMapper {
    StuAlter forEach(StuAlter stuAlter);
    int AuditUpdate(StuAlter stuAlter);
    int cover(StuAlter stuAlter);
    void pass(@Param("stuAcc")String stuAcc);
}
