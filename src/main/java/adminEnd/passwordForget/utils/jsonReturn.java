package adminEnd.passwordForget.utils;

import com.alibaba.fastjson.JSONObject;

public class jsonReturn {

    /**
     *
     * @param code 状态码
     * @param msg  运行结果信息
     * @return 用于响应的json对象
     */
    public static JSONObject returnJson(String code,String msg){
        JSONObject object = new JSONObject();
        object.put("code",code);
        object.put("msg",msg);
        return object;
    }
}
