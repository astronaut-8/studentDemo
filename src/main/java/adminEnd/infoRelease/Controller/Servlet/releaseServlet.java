package adminEnd.infoRelease.Controller.Servlet;

import adminEnd.infoRelease.entity.reqAmand;
import adminEnd.infoRelease.utils.jsonCatch;
import com.alibaba.fastjson.JSONObject;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import adminEnd.infoRelease.service.*;
import adminEnd.infoRelease.utils.*;

@WebServlet(value = "/admin/infoRelease")
public class releaseServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        super.doGet(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        JSONObject reqJson = jsonCatch.getJson(req); //获取请求json
        reqAmand requestAmand = new reqAmand();
        String msg = reqJson.getString("msg");
        if (reqJson.containsKey("stuName")){
            requestAmand.setStuName(reqJson.getString("stuName"));
        }
        if(reqJson.containsKey("stuDirection")){
            requestAmand.setStuDirection(reqJson.getString("stuDirection"));
        }//确定查找因素

        resp.setContentType("application/json; charset=UTF-8");
        PrintWriter out = resp.getWriter();
        int[] idList = releaseService.getStuId(requestAmand);
        JSONObject respJson;
        if (idList.length == 0){ //判断是否找到学生
            respJson = jsonReturn.returnJson("404","找不到学生");
        }else{
            releaseService.updateMessage(idList,msg);
            respJson = jsonReturn.returnJson("ok","信息发布完成");
        }
        out.println(respJson);
    }
}
