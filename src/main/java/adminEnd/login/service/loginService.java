package adminEnd.login.service;

import adminEnd.login.utils.getSqlSession;
import org.apache.ibatis.session.SqlSession;
import adminEnd.login.Mapper.*;

import java.io.IOException;

public class loginService {
    /**
     *
     * @param admAcc 管理端账户
     * @param admPassword 管理端密码
     * @return 是否存在此用户的boolean
     */
    public static boolean loginJudge(String admAcc,String admPassword){
        try {
            SqlSession sqlSession = getSqlSession.getSession();
            login admCount = sqlSession.getMapper(login.class);
            return admCount.admSelect(admAcc, admPassword) != null;
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    /**
     *
     * @param token token
     * @param admAcc 需要跟新token的管理端账号
     * @throws IOException io流错误
     */
    public static void updateToken(String token,String admAcc) throws IOException {
        SqlSession sqlSession = getSqlSession.getSession();
        login admCount = sqlSession.getMapper(login.class);
        admCount.tokenUpdate(token,admAcc);
        sqlSession.commit();
        sqlSession.close();
    }

        public static void main(String[] args){
            System.out.println(loginJudge("2024","137321"));
        }

}
