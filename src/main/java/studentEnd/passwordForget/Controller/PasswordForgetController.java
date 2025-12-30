package studentEnd.passwordForget.Controller;

import com.alibaba.fastjson.JSON;
import studentEnd.infoRelated.entity.Student;
import studentEnd.infoRelated.utils.BasicResultVO1;
import studentEnd.passwordForget.service.PasswordForgetService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
@WebServlet("/student/passwordForget")
public class PasswordForgetController extends HttpServlet {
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
        //封装对象
        Student student = JSON.parseObject(jsonString, Student.class);
        //调用方法
        PasswordForgetService passwordForgetService = new PasswordForgetService();
        Student student1 = passwordForgetService.SelectByAnswer(student);
        if(student1 != null){
            String stuName1 = student1.getStuName();
            passwordForgetService.PasswordReset1("123456",stuName1);
            resp.setContentType("application/json;charset=utf-8");
            BasicResultVO1<Void> resultVO = BasicResultVO1.success("密码已重置");
            resp.getWriter().write(JSON.toJSONString(resultVO));
        }else{
            resp.setContentType("application/json;charset=utf-8");
            BasicResultVO1<Object> resultVO = BasicResultVO1.fail("信息有误，密码未重置");
            resp.getWriter().write(JSON.toJSONString(resultVO));
        }
    }
}
