package adminEnd.stuManagement.service;
import adminEnd.stuManagement.utils.*;
import org.apache.ibatis.session.SqlSession;
import adminEnd.stuManagement.Mapper.*;
public class deleteStuService {
    public static int delete(String stuAcc){
        try {
            SqlSession sqlSession = getSqlSession.getSession();
            deleteStu ds = sqlSession.getMapper(deleteStu.class);
            int res = ds.deleteStudent(stuAcc);
            sqlSession.commit();
            sqlSession.close();
            return res;
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
