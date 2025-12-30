package adminEnd.stuManagement.Controller.Delete;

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

@WebServlet(value = "/admin/delete")
public class deleteServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        super.doGet(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        JSONObject reqJson = jsonCatch.getJson(req);
        String stuAcc = reqJson.getString("stuAcc");
        int res = deleteStuService.delete(stuAcc);
        resp.setContentType("application/json;charset = UTF-8");
        PrintWriter out = resp.getWriter();
        JSONObject respJSon;
        if (res == 1) {
            respJSon = jsonReturn.returnJson("ok", "删除完成");
        } else if (res == 0) {
            respJSon = jsonReturn.returnJson("404", "没有找到这个账号");
        } else {
            respJSon = jsonReturn.returnJson("error", "出现未知错误，请联系后端");
        }
        out.println(respJSon);
    }
}
