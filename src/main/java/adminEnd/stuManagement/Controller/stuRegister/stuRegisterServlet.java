package adminEnd.stuManagement.Controller.stuRegister;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

import adminEnd.stuManagement.utils.*;
import adminEnd.stuManagement.service.*;
import com.alibaba.fastjson.JSONObject;

@WebServlet(value = "/admin/stuRegister")
public class stuRegisterServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        super.doGet(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        JSONObject reqJSon = jsonCatch.getJson(req);
        String stuAcc = reqJSon.getString("stuAcc");
        String stuName = reqJSon.getString("stuName");
        String res = stuRegisterService.registerStu(stuAcc,stuName);
        resp.setContentType("application/json; charset=UTF-8");
        PrintWriter out = resp.getWriter();
        JSONObject respJson;
        if (res.equals("error")){
            respJson = jsonReturn.returnJson("error","发生未知错误");
        } else if (res.equals("repeat")) {
            respJson = jsonReturn.returnJson("repeat","学生账户重复");
        }else {
            respJson = jsonReturn.returnJson("ok","创建完成");
        }
        out.println(respJson);
    }
}
