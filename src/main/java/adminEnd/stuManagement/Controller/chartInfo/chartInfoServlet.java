package adminEnd.stuManagement.Controller.chartInfo;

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

@WebServlet(value = "/admin/chartInfo")
public class chartInfoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String chart = stuInfoChartService.analysisDirection();
        resp.setContentType("application/json;charset = UTF-8");
        PrintWriter out = resp.getWriter();
        JSONObject respJson;
        if (!chart.equals("error")) {
            respJson = jsonReturn.returnJson("ok", "图表信息获取成功");
            respJson.put("data",chart);
        }else{
            respJson = jsonReturn.returnJson("error","我也不知道哪里错了，如果出现这个情况，就完蛋了");
        }
        out.println(respJson);

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
       System.out.println("孩子这次是post");
    }
}
