package adminEnd.register.utils;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class jsonCatch {

    //获取req中的json

    public  static JSONObject getJson(HttpServletRequest request)throws IOException {
        StringBuilder str = new StringBuilder();
        String jsonString = null;

        //try-with-resources
        try{
            InputStreamReader inputStreamReader = new InputStreamReader(request.getInputStream(), StandardCharsets.UTF_8);
            int respInt = inputStreamReader.read();
            while (respInt!=-1){
                str.append((char) respInt);
                respInt = inputStreamReader.read();
                jsonString=String.valueOf(str);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        //转换成JSONObject类
        return JSON.parseObject(jsonString);
    }
}