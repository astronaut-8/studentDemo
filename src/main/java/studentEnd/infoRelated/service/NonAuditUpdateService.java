package studentEnd.infoRelated.service;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import studentEnd.infoRelated.entity.Student;
import studentEnd.infoRelated.utils.SqlSessionFactoryUtils;
import studentEnd.infoRelated.Mapper.NonAuditUpdateMapper;


public class NonAuditUpdateService {
    SqlSessionFactory factory = SqlSessionFactoryUtils.getSqlSessionFactory();
    public int NonAuditUpdate(Student student){
        //2. 获取SqlSession
        SqlSession sqlSession = factory.openSession(true);
        //3. 获取LoginMapper
        NonAuditUpdateMapper mapper = sqlSession.getMapper(NonAuditUpdateMapper.class);
        //4. 调用方法
        int i = mapper.NonAuditUpdate(student);
        sqlSession.close();
        return i;
    }
}
