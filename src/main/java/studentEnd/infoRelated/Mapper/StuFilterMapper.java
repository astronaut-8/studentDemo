package studentEnd.infoRelated.Mapper;

import org.apache.ibatis.annotations.Mapper;
import studentEnd.infoRelated.entity.Student;

@Mapper
public interface StuFilterMapper {
    Student selectByToken (String stuToken);
    int setToken(String stuAcc,String token);
}
