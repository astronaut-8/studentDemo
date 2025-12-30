package adminEnd.stuManagement.Controller.infoCheck;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import adminEnd.stuManagement.service.*;
import adminEnd.stuManagement.entity.checkEntity;
import adminEnd.stuManagement.utils.*;
import com.alibaba.fastjson.JSONObject;
@WebServlet(value = "/admin/getInfoCheck")
public class getCheckInfoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        ArrayList<checkEntity> temp1 = stuInfoCheckService.getOldInfo();
        ArrayList<checkEntity> temp2 = stuInfoCheckService.getNewInfo();
        boolean flag = temp1.size() == temp2.size();
        String oldData = JSONObject.toJSONString(temp1);
        String newData = JSONObject.toJSONString(temp2);
        resp.setContentType("application/json;charset = UTF-8");
        PrintWriter out = resp.getWriter();
        JSONObject respJson;
        if (flag){
            respJson = jsonReturn.returnJson("ok","数据返回成功");
            respJson.put("oldData",oldData);
            respJson.put("newData",newData);
        }else{
            respJson = jsonReturn.returnJson("error","发生了致命错误");
        }
        out.println(respJson);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("这次也用get");
    }
}
