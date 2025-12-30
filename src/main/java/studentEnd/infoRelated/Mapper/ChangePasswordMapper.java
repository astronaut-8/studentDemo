package studentEnd.infoRelated.Mapper;

import org.apache.ibatis.annotations.Mapper;
import studentEnd.infoRelated.entity.Student;

@Mapper
public interface ChangePasswordMapper {
        Student selectByOldPassword  (String stuAcc);

        int setPassword(String stuAcc,String newPassword1);
}
