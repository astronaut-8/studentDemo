package adminEnd.stuManagement.Controller.Amand;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

import adminEnd.stuManagement.utils.*;
import adminEnd.stuManagement.service.*;
import adminEnd.stuManagement.entity.amandStu;
import com.alibaba.fastjson.JSONObject;
@WebServlet(value = "/admin/amand")
public class stuAmandServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        JSONObject reqJson = jsonCatch.getJson(req);
        amandStu infoAmand = classMake(reqJson);
        String res = stuAmandService.studentInfoAmand(infoAmand);
        resp.setContentType("application/json;charset = UTF-8");
        PrintWriter out = resp.getWriter();
        JSONObject respJson;
        if (res.equals("ok")){
            respJson = jsonReturn.returnJson("ok","修改成功");
        } else if (res.equals("none")) {
            respJson = jsonReturn.returnJson("404","找不到账号");
        }else{
            respJson = jsonReturn.returnJson("error","出现未知错误");
        }
        out.println(respJson);
    }
    public static amandStu classMake(JSONObject reqJson){
        amandStu temp = new amandStu();
        temp.setStuAcc(reqJson.getString("stuAcc"));
        if (reqJson.containsKey("stuJob")){
            temp.setStuJob(reqJson.getString("stuJob"));
        }
        if (reqJson.containsKey("stuCollege")){
            temp.setStuCollege(reqJson.getString("stuCollege"));
        }
        if (reqJson.containsKey("stuDirection")){
            temp.setStuDirection(reqJson.getString("stuDirection"));
        }
        if (reqJson.containsKey("stuAwards")){
            temp.setStuAwards(reqJson.getString("stuAwards"));
        }
        return temp;
    }
}
