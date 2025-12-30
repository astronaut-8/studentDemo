package adminEnd.passwordForget.utils;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class jsonCatch {
    /**
     *
     * @param request 请求头
     * @return 返回jsonObject对象
     * @throws IOException io流错误
     */
    public static JSONObject getJson(HttpServletRequest request) throws IOException {
        InputStreamReader inputStreamReader = new InputStreamReader(request.getInputStream(), StandardCharsets.UTF_8);
        StringBuilder str = new StringBuilder();
        int respInt = inputStreamReader.read();
        while (respInt!=-1){
            str.append((char) respInt);
            respInt = inputStreamReader.read();
        }

        String jsonString=String.valueOf(str);
        //转换成JSONObject类
        return JSON.parseObject(jsonString);
    }
}
