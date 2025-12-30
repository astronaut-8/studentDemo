package studentEnd.login.utils;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;

import javax.servlet.ServletRequest;
import javax.servlet.http.HttpServletRequest;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class JsonCatch {
       public static JSONObject getJson(HttpServletRequest request) throws IOException {
            /*StringBuilder str = new StringBuilder();
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(request.getInputStream(), StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    str.append(line);
                }
            }
           String string=String.valueOf(str);
           return JSON.parseObject(string);*/
           InputStreamReader inputStreamReader = new InputStreamReader(request.getInputStream(), StandardCharsets.UTF_8);
           StringBuilder str = new StringBuilder();
           int respInt = inputStreamReader.read();
           while(respInt!=-1){
               str.append((char)respInt);
               respInt = inputStreamReader.read();
           }
           String string = String.valueOf(str);
           return JSON.parseObject(string);


        }








}
