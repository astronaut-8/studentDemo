package adminEnd.passwordForget.Controller;


import com.alibaba.fastjson.JSONObject;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

import adminEnd.passwordForget.utils.*;
import adminEnd.passwordForget.service.*;


@WebServlet(value = "/admin/passwordForget")
public class passwordForgetServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        super.doGet(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        JSONObject reqJson = jsonCatch.getJson(req);
        String admAcc = reqJson.getString("admAcc");
        String admName = reqJson.getString("admName");
        String admKey = reqJson.getString("admKey");
        String res = passwordForgetService.getPass(admAcc,admName,admKey);
        resp.setContentType("application/json; charset=UTF-8");
        PrintWriter out = resp.getWriter();
        JSONObject respJson;
        if (res.equals("error")){ //判断是否成功获取到密码
            respJson = jsonReturn.returnJson("404","管理员信息匹配失败");
        }else{
            respJson = jsonReturn.returnJson("ok","密码获取成功");
            respJson.put("password",res);
        }
        out.println(respJson);
    }
}
