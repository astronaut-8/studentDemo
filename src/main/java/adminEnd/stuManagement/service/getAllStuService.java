package adminEnd.stuManagement.service;
import adminEnd.stuManagement.utils.*;
import adminEnd.stuManagement.Mapper.getAllStu;
import com.alibaba.fastjson.JSONObject;
import org.apache.ibatis.session.SqlSession;

import adminEnd.stuManagement.entity.allStu;
import java.util.ArrayList;

public class getAllStuService {
    public static String allStuInfo(){
        try{
            SqlSession sqlSession = getSqlSession.getSession();
            getAllStu gas = sqlSession.getMapper(getAllStu.class);
            ArrayList<allStu> temp = gas.selectAllStu();
            sqlSession.close();
            if (temp.isEmpty()){
                return "none";
            }else{
                return JSONObject.toJSONString(temp);
            }
        }catch(Exception e){
            throw new RuntimeException(e);
        }
    }
}
