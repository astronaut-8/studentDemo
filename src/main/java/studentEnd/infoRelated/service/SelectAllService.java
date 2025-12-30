package studentEnd.infoRelated.service;


import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import studentEnd.infoRelated.entity.Student;
import studentEnd.infoRelated.utils.SqlSessionFactoryUtils;

import studentEnd.infoRelated.Mapper.SelectAllMapper;

public class SelectAllService {
    SqlSessionFactory factory = SqlSessionFactoryUtils.getSqlSessionFactory();

    //调用LoginMapper.selectAll()
    //登录功能
    public Student SelectAllByAcc(Student student){
        //2. 获取SqlSession
        SqlSession sqlSession = factory.openSession();
        //3. 获取LoginMapper
        SelectAllMapper mapper = sqlSession.getMapper(SelectAllMapper.class);

        //4. 调用方法
        Student student1 = mapper.SelectAllByAcc(student);

        sqlSession.close();

        return student1;
    }
}
