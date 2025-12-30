package adminEnd.infoRelease.service;

import adminEnd.infoRelease.Mapper.infoRelease;
import org.apache.ibatis.session.SqlSession;

public class filterService {
    /**
     *
     * @param token token
     * @return token是否存在
     */
    public static boolean searchToken(String token){
        try {
            SqlSession sqlSession = adminEnd.infoRelease.utils.getSqlSession.getSession();
            infoRelease info = sqlSession.getMapper(infoRelease.class);
            String[] res = info.searchToken(token);
            return res.length != 0;
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
