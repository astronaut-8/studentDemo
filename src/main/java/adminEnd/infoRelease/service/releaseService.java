package adminEnd.infoRelease.service;
import adminEnd.infoRelease.entity.*;
import org.apache.ibatis.session.SqlSession;
import adminEnd.infoRelease.Mapper.*;
import java.io.IOException;

public class releaseService {
    /**
     *
     * @param requestAmand 请求参数的实体类
     * @return 符合要求的学生ID数组
     */
    public static int[] getStuId(reqAmand requestAmand){
        try {
            SqlSession sqlSession = adminEnd.infoRelease.utils.getSqlSession.getSession();

            infoRelease info = sqlSession.getMapper(infoRelease.class);
            return info.requiredId(requestAmand);

        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    /**
     *
     * @param idList 存放学生id的数组
     * @param msg 要发送的msg
     */
    public static void updateMessage(int[] idList,String msg){
        try {
            SqlSession sqlSession = adminEnd.infoRelease.utils.getSqlSession.getSession();
            infoRelease info = sqlSession.getMapper(infoRelease.class);
            for (int id:idList){
                info.addMsg(id,msg);
            }
            sqlSession.commit();
            sqlSession.close();
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

}
