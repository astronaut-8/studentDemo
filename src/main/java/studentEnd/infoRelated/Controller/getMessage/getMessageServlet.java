package studentEnd.infoRelated.Controller.getMessage;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

import com.alibaba.fastjson.JSONObject;
import studentEnd.infoRelated.service.*;

@WebServlet(value = "/student/getMessage")
public class getMessageServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int stuId = Integer.parseInt(req.getParameter("stuId"));
        String[] res = getMessageService.message(stuId);
        resp.setContentType("application/json;charset = UTF-8");
        PrintWriter out = resp.getWriter();
        JSONObject respJson = new JSONObject();
        if (res.length == 0){
            respJson.put("code","none");
            respJson.put("msg","没有收到的信息");
        }else{
            respJson.put("code","ok");
            respJson.put("msg","收到了信息");
            respJson.put("data",JSONObject.toJSONString(res));
        }
        out.println(respJson);
    }
}
