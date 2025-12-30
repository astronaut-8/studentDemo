package studentEnd.login.Mapper;

import org.apache.ibatis.annotations.Mapper;
import studentEnd.infoRelated.entity.Student;

@Mapper
public interface LoginMapper {
        Student selectAll(Student student);
}
