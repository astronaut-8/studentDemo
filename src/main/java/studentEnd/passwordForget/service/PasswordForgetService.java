package studentEnd.passwordForget.service;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import studentEnd.infoRelated.entity.Student;
import studentEnd.infoRelated.utils.SqlSessionFactoryUtils;
import studentEnd.passwordForget.Mapper.PasswordForgetMapper;

public class PasswordForgetService {
    SqlSessionFactory factory = SqlSessionFactoryUtils.getSqlSessionFactory();



    public Student SelectByAnswer(Student student){
        //2. 获取SqlSession
        SqlSession sqlSession = factory.openSession();
        //3. 获取LoginMapper
        PasswordForgetMapper mapper = sqlSession.getMapper(PasswordForgetMapper.class);
        //4. 调用方法
        Student student1 = mapper.SelectByAnswer(student);
        sqlSession.close();
        return student1;
    }


    public void PasswordReset1(String stuPassword,String stuName){
        //2. 获取SqlSession
        SqlSession sqlSession = factory.openSession(true);
        //3. 获取LoginMapper
        PasswordForgetMapper mapper = sqlSession.getMapper(PasswordForgetMapper.class);
        //4. 调用方法
        mapper.PasswordReset(stuPassword,stuName);
        sqlSession.close();
    }
}
