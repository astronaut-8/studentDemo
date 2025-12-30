package adminEnd.stuManagement.service;

import java.util.HashMap;
import adminEnd.stuManagement.Mapper.*;
import adminEnd.stuManagement.utils.getSqlSession;
import com.alibaba.fastjson.JSONObject;
import org.apache.ibatis.session.SqlSession;

public class stuInfoChartService {
    public static String analysisDirection(){
        try {
            HashMap<String,Integer> map = new HashMap<>();
            SqlSession sqlSession = getSqlSession.getSession();
            stuInfoChart sic = sqlSession.getMapper(stuInfoChart.class);
            String[] dirList = sic.selectDirection();
            for (String temp : dirList){
                if (!map.containsKey(temp)){
                    map.put(temp,1);
                }else{
                    map.put(temp,map.get(temp)+1);
                }
            }
            sqlSession.close();
            return JSONObject.toJSONString(map);
        }catch (Exception e){
            //throw new RuntimeException(e);
            return "error";
        }

    }

    public static void main(String[] args) {
        System.out.println(analysisDirection());
    }
}
