package studentEnd.infoRelated.service;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import studentEnd.infoRelated.entity.StuAlter;
import studentEnd.infoRelated.utils.SqlSessionFactoryUtils;
import studentEnd.infoRelated.Mapper.AuditUpdateMapper;


public class AuditUpdateService {
    SqlSessionFactory factory = SqlSessionFactoryUtils.getSqlSessionFactory();
    public int AuditUpdate(StuAlter stuAlter){
        //2. 获取SqlSession
        SqlSession sqlSession = factory.openSession(true);
        //3. 获取LoginMapper
        AuditUpdateMapper mapper = sqlSession.getMapper(AuditUpdateMapper.class);
        //4. 调用方法
        int flag = mapper.AuditUpdate(stuAlter);
        sqlSession.close();
        return flag;
    }

    public StuAlter forEach(StuAlter stuAlter){
        //2. 获取SqlSession
        SqlSession sqlSession = factory.openSession(true);
        //3. 获取LoginMapper
        AuditUpdateMapper mapper = sqlSession.getMapper(AuditUpdateMapper.class);
        //4. 调用方法
        StuAlter stuAlter1 = mapper.forEach(stuAlter);
        sqlSession.close();
        return stuAlter1;
    }
    public int cover(StuAlter stuAlter){
        //2. 获取SqlSession
        SqlSession sqlSession = factory.openSession(true);
        //3. 获取LoginMapper
        AuditUpdateMapper mapper = sqlSession.getMapper(AuditUpdateMapper.class);
        //4. 调用方法
        int cover = mapper.cover(stuAlter);
        sqlSession.close();
        return cover;
    }
    public void updatePass(String stuAcc){
        try {
            SqlSession sqlSession = factory.openSession(true);
            AuditUpdateMapper mapper = sqlSession.getMapper(AuditUpdateMapper.class);
            mapper.pass(stuAcc);
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }


}
