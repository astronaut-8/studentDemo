package studentEnd.login.service;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import studentEnd.infoRelated.entity.Student;
import studentEnd.infoRelated.utils.SqlSessionFactoryUtils;
import studentEnd.login.Mapper.LoginMapper;


public class LoginService {

    SqlSessionFactory factory = SqlSessionFactoryUtils.getSqlSessionFactory();

    //调用LoginMapper.selectAll()
    //登录功能
    public Student login(Student student){
        //2. 获取SqlSession
        SqlSession sqlSession = factory.openSession();
        //3. 获取LoginMapper
        LoginMapper mapper = sqlSession.getMapper(LoginMapper.class);

        //4. 调用方法
        Student student1 = mapper.selectAll(student);

        sqlSession.close();

        return student1;
    }


}
