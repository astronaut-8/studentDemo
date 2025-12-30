package adminEnd.login.Controller.Servlet;

import adminEnd.login.utils.jsonCatch;
import adminEnd.login.utils.jsonReturn;
import adminEnd.login.service.*;

import com.alibaba.fastjson.JSONObject;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.UUID;

@WebServlet(value = "/admin/Login")
public class stuLogin extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        super.doGet(req, resp);

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        JSONObject jsonobject = jsonCatch.getJson(req);
        String admAcc = jsonobject.getString("admAcc");
        String admPassword = jsonobject.getString("admPassword");
        //String admVerifyCode = jsonobject.getString("admVerifyCode");
        //String codeAnswer = (String)req.getSession().getAttribute("captcha");
        boolean flag1 = loginService.loginJudge(admAcc,admPassword);
        //boolean flag2 = admVerifyCode.equals(codeAnswer);

//        System.out.println(admAcc);
//        System.out.println(admPassword);
        resp.setContentType("application/json; charset=UTF-8");
        PrintWriter out = resp.getWriter();
        if (flag1){ //验证码板块还没处理好
            JSONObject returnJson = jsonReturn.returnJson("ok","登录成功");
            String token = UUID.randomUUID().toString();
            returnJson.put("token",token);
            loginService.updateToken(token,admAcc);
            out.println(returnJson);
        }else{
            JSONObject returnJson =jsonReturn.returnJson("401","登录失败");
            out.println(returnJson);
        }

    }
}
