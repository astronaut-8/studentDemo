package studentEnd.infoRelated.service;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import studentEnd.infoRelated.Mapper.StuFilterMapper;
import studentEnd.infoRelated.entity.Student;
import studentEnd.infoRelated.utils.SqlSessionFactoryUtils;


public class StuFilterServlet {
    SqlSessionFactory factory = SqlSessionFactoryUtils.getSqlSessionFactory();

    public void upToken(String stuAcc,String token) {
        SqlSession sqlSession = factory.openSession(true);

        StuFilterMapper mapper = sqlSession.getMapper(StuFilterMapper.class);
        mapper.setToken(stuAcc,token);

    }

    public boolean CheckToken(String token) {
        SqlSession sqlSession = factory.openSession();
        StuFilterMapper mapper = sqlSession.getMapper(StuFilterMapper.class);

        //4. 调用方法
        Student student = mapper.selectByToken(token);
        // 比对
        boolean matched = student != null ;
        sqlSession.close();

        return matched;
    }
}
