package adminEnd.stuManagement.Controller.infoCheck;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

import adminEnd.stuManagement.service.*;

import adminEnd.stuManagement.utils.*;
import com.alibaba.fastjson.JSONObject;

@WebServlet(value = "/admin/infoCheck")
public class checkInfoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        JSONObject reqJson = jsonCatch.getJson(req);
        String stuAlterAcc = reqJson.getString("stuAcc");
        String res = stuInfoCheckService.updateStuInfo(stuAlterAcc);
        resp.setContentType("application/json;charset = UTF-8");
        PrintWriter out = resp.getWriter();
        JSONObject respJson;
        if (res.equals("none")){
            respJson = jsonReturn.returnJson("none","没有找到此账号的修改请求");
        } else if (res.equals("not found")) {
            respJson = jsonReturn.returnJson("404","没有找到需要修改的学生对象");
        } else if (res.equals("fatal error")) {
            respJson = jsonReturn.returnJson("error","发生致命错误");
        }else{
            respJson = jsonReturn.returnJson("ok","修改成功");
        }
        out.println(respJson);
    }
}
