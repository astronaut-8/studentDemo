package adminEnd.stuManagement.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import adminEnd.stuManagement.entity.*;
import adminEnd.stuManagement.Mapper.*;
import adminEnd.stuManagement.utils.*;
import com.alibaba.fastjson.JSONObject;
import org.apache.ibatis.session.SqlSession;


public class stuSearchService {
    public static String searchStu(Map<String,String> map){
        try {
            SqlSession sqlSession = getSqlSession.getSession();
            studentSearch ss = sqlSession.getMapper(studentSearch.class);
            ArrayList<searchStu> temp = ss.search(map);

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

    public static void main(String[] args) {
        Map<String,String> map = new HashMap<>();
        map.put("stuDirection","java");
        map.put("stuName","mary");
        System.out.println(searchStu(map));
    }
}
