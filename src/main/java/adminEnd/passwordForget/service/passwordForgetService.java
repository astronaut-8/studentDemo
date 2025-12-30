package adminEnd.passwordForget.service;

import adminEnd.passwordForget.utils.*;
import org.apache.ibatis.session.SqlSession;
import adminEnd.passwordForget.Mapper.*;

public class passwordForgetService {
    /**
     *
     * @param admAcc 账户
     * @param admName 真实姓名
     * @param admKey 注册校验密钥
     * @return 返回数据库查询结果，找到返回密码，否则返回error
     */
    public static String getPass(String admAcc,String admName,String admKey){
        try {
            SqlSession sqlSession = getSqlSession.getSession();
            searchPassword seaPassword = sqlSession.getMapper(searchPassword.class);
            String[] res = seaPassword.findPassword(admAcc,admName,admKey);
            sqlSession.close();
            if (res.length != 0){
                return res[0];
            }else{
                return "error";
            }
        }catch (Exception e){
            throw new RuntimeException(e);
        }

    }

//    public static void main(String[] args) {
//        System.out.println(getPass("2024","mick","come"));
//    }
}
