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

@WebServlet(value = "/admin/resetPass")
public class updatePassServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String stuAcc = req.getParameter("stuAcc");
        stuInfoCheckService.pass(stuAcc);
        JSONObject respJson = jsonReturn.returnJson("ok","跟新完成");
        resp.setContentType("application/json;charset = UTF-8");
        PrintWriter out = resp.getWriter();
        out.println(respJson);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

    }
}
