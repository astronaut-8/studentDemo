package adminEnd.stuManagement.Controller.getAll;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


import adminEnd.stuManagement.utils.*;
import adminEnd.stuManagement.service.getAllStuService;
import com.alibaba.fastjson.JSONObject;

@WebServlet(value = "/admin/getAll")
public class getAllStuServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String res = getAllStuService.allStuInfo();
        resp.setContentType("application/json;charset = UTF-8");
        PrintWriter out = resp.getWriter();
        JSONObject respJson;
        if (res.equals("none")){
            respJson = jsonReturn.returnJson("none","数据库中没有学生数据!!!");
        }else{
            respJson = jsonReturn.returnJson("ok","所有数据返回完成");
            respJson.put("data",res);
        }
        out.println(respJson);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("不是牢弟，这次用get啊");
    }
}
