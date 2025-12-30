package studentEnd.passwordForget.Mapper;

import org.apache.ibatis.annotations.Param;
import studentEnd.infoRelated.entity.Student;

public interface PasswordForgetMapper {
    Student SelectByAnswer(Student student);

    void PasswordReset(@Param("stuPassword") String stuPassword, @Param("stuName") String stuName);

}
