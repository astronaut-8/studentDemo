package studentEnd.infoRelated.service;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import studentEnd.infoRelated.utils.SqlSessionFactoryUtils;
import studentEnd.infoRelated.Mapper.*;
public class getMessageService {
    public static String[] message(int stuId){

        try{
            SqlSessionFactory factory = SqlSessionFactoryUtils.getSqlSessionFactory();
            SqlSession sqlSession = factory.openSession(true);

            getStuMsg gsm = sqlSession.getMapper(getStuMsg.class);

            return gsm.selectMessage(stuId);

        }catch (Exception e){
            throw new RuntimeException(e);
        }

    }

}
