package studentEnd.infoRelated.Controller.infoAmand1;

import com.alibaba.fastjson.JSON;
import studentEnd.infoRelated.entity.Student;
import studentEnd.infoRelated.utils.BasicResultVO1;
import studentEnd.infoRelated.service.NonAuditUpdateService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
@WebServlet("/student/infoAmand1")
public class NonAuditUpdateController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        this.doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        //获取信息
        BufferedReader reader = req.getReader();
        StringBuilder jsonBuilder = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            jsonBuilder.append(line);
        }
        String jsonString = jsonBuilder.toString();
        //创建对象
        Student student = JSON.parseObject(jsonString, Student.class);
        //调用方法
        NonAuditUpdateService nonAuditUpdateService = new NonAuditUpdateService();
        int i = nonAuditUpdateService.NonAuditUpdate(student);
        resp.setContentType("application/json;charset=utf-8");
        if(i > 0){
            //返回json数据
            BasicResultVO1<Void> resultVO = BasicResultVO1.success("信息无需审核，已修改成功");
            resp.getWriter().write(JSON.toJSONString(resultVO));
        }else{
            BasicResultVO1<Object> resultVO = BasicResultVO1.fail("信息修改失败，账号不正确");
            resp.getWriter().write(JSON.toJSONString(resultVO));
        }
    }
}


























