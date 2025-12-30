package studentEnd.login.Controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import studentEnd.infoRelated.entity.Student;
import studentEnd.infoRelated.service.StuFilterServlet;
import studentEnd.login.service.LoginService;
import studentEnd.login.utils.BasicResultVO;
import studentEnd.login.utils.JsonCatch;


import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.UUID;

@WebServlet("/student/Login")
public class LoginController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        this.doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 修改乱码
        req.setCharacterEncoding("UTF-8");

        JSONObject jsonObject = JsonCatch.getJson(req);
        // 获取页面数据
        String stuAcc = jsonObject.getString("stuAcc");
        String stuPassword = jsonObject.getString("stuPassword");
        String stuRemPassStr = jsonObject.getString("stuRemPass");
        String stuAutoLoginStr = jsonObject.getString("stuAutoLogin");

        boolean stuRemPass = Boolean.parseBoolean(stuRemPassStr);
        boolean stuAutoLogin = Boolean.parseBoolean(stuAutoLoginStr);

        // 创建并封装对象
        Student student = new Student();
        student.setStuAcc(stuAcc);
        student.setStuPassword(stuPassword);


        // 调用登录方法
        LoginService loginService = new LoginService();
        Student student1 = null;
        try {
            student1 = loginService.login(student);
        } catch (Exception e) {
            // 处理异常，例如记录日志、发送通知等
            e.printStackTrace();
        }

        // 验证登录结果
        if (student1 != null) {
            // 登录成功
            // 这里可以生成token，并返回给前端
            String token = UUID.randomUUID().toString();
            //存token
            StuFilterServlet stuFilterServlet = new StuFilterServlet();
            stuFilterServlet.upToken(stuAcc,token);

            // 返回JSON响应
            resp.setContentType("application/json;charset=utf-8");

            // 构建JSON响应
            JSONObject jsonResponse = new JSONObject();
            jsonResponse.put("token", token);
            BasicResultVO<Student> resultVO = BasicResultVO.success("登录成功", token);
            resp.getWriter().write(JSON.toJSONString(resultVO));

            // 如果选中“记住密码”，请设置一个 cookie 来记住用户的登录信息
            if (stuRemPass) {

                Cookie remPassCookie = new Cookie("rememberPassword", "true");
                remPassCookie.setMaxAge(30 * 24 * 60 * 60); // 30 days
                remPassCookie.setPath("/"); // Cookie 可从整个应用程序访问
                resp.addCookie(remPassCookie);
            }

            // 如果选中自动登录，请设置用于自动登录的 cookie 或令牌
            if (stuAutoLogin) {
                Cookie autoLoginCookie = new Cookie("autoLogin", "true");
                autoLoginCookie.setMaxAge(30 * 24 * 60 * 60); //  30 days
                autoLoginCookie.setPath("/"); // Cookie 可从整个应用程序访问
                resp.addCookie(autoLoginCookie);
            }

        } else {
            // 登录失败
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND); // 设置状态码为404

            // 返回JSON响应
            resp.setContentType("application/json;charset=utf-8");
            resp.setCharacterEncoding("UTF-8");

            // 构建JSON响应

            BasicResultVO<Student> resultVO = BasicResultVO.fail("登录失败");
            resp.getWriter().write(JSON.toJSONString(resultVO));


        }



    }
}
























