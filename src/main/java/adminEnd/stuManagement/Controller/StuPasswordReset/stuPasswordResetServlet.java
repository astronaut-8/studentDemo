package adminEnd.stuManagement.Controller.StuPasswordReset;

import com.alibaba.fastjson.JSONObject;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

import adminEnd.stuManagement.utils.*;
import adminEnd.stuManagement.service.*;


@WebServlet(value = "/admin/stuPasswordReset")
public class stuPasswordResetServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        super.doGet(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            JSONObject reqJson = jsonCatch.getJson(req);
            String stuAcc = reqJson.getString("stuAcc");
            int res = resetStuPasswordServlce.passwordReset(stuAcc);
            resp.setContentType("application/json; charset=UTF-8");
            PrintWriter out = resp.getWriter();
            JSONObject respJson;
            if (res == 1){
                respJson = jsonReturn.returnJson("ok","密码重置成功");
            } else if (res == 0) {
                respJson = jsonReturn.returnJson("404","未找到此用户");
            }else{
                respJson = jsonReturn.returnJson("error","发生未知错误");
            }
            out.println(respJson);

        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
