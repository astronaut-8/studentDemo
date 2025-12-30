package adminEnd.stuManagement.Controller.Search;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;
import adminEnd.stuManagement.service.*;
import adminEnd.stuManagement.utils.*;
import com.alibaba.fastjson.JSONObject;

@WebServlet(value = "/admin/search")
public class searchServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        super.doGet(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        JSONObject reqJson = jsonCatch.getJson(req);
        Map<String, String> map = new HashMap<>();
        if (reqJson.containsKey("stuName")) {
            map.put("stuName", reqJson.getString("stuName"));
        }
        if (reqJson.containsKey("stuDirection")) {
            map.put("stuDirection", reqJson.getString("stuDirection"));
        }
        String res = stuSearchService.searchStu(map);
        resp.setContentType("application/json;charset = UTF-8");
        PrintWriter out = resp.getWriter();
        JSONObject respJson;
        if (res.equals("none")){
            respJson = jsonReturn.returnJson("404","not found");
        }else{
            respJson = jsonReturn.returnJson("ok","数据获取正常");
            respJson.put("data",res);
        }
        out.println(respJson);
    }
}
