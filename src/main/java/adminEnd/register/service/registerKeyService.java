package adminEnd.register.service;
import adminEnd.register.Mapper.registerMapper;
import adminEnd.register.utils.getSqlSession;
import org.apache.ibatis.session.SqlSession;

import java.io.IOException;

public class registerKeyService {
    public static String checkKey(String key){
        //判断密匙是否存在
        try {
            SqlSession sqlSession = null;
            sqlSession = getSqlSession.getSession();
            registerMapper registerMapper  = sqlSession.getMapper(registerMapper.class);

            String[] admKeyIsUsed = registerMapper.selectAdminKey(key);
        if (admKeyIsUsed.length == 0){
            return key;
        } else {
        return "0";
        }
    }catch (IOException e) {
            throw new RuntimeException(e);}
}
}
