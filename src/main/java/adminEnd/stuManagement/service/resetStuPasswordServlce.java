package adminEnd.stuManagement.service;
import adminEnd.stuManagement.utils.*;
import org.apache.ibatis.session.SqlSession;
import adminEnd.stuManagement.Mapper.*;

public class resetStuPasswordServlce {
    public static int passwordReset(String stuAcc){
        try {
            SqlSession sqlSession = getSqlSession.getSession();
            stuPasswordReset passReset = sqlSession.getMapper(stuPasswordReset.class);
            int i = passReset.reset(stuAcc);
            sqlSession.commit();
            sqlSession.close();
            return i;
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }


}
