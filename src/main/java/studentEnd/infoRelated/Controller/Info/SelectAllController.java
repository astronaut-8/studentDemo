package studentEnd.infoRelated.Controller.Info;

import com.alibaba.fastjson.JSON;
import studentEnd.infoRelated.entity.Student;
import studentEnd.infoRelated.utils.BasicResultVO1;
import studentEnd.infoRelated.service.SelectAllService;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/student/info")
public class SelectAllController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取账号
        String stuAcc = req.getParameter("stuAcc");
        //封装对象
        Student student = new Student();
        student.setStuAcc(stuAcc);
        //调用方法
        SelectAllService selectAllService = new SelectAllService();
        Student student1 = selectAllService.SelectAllByAcc(student);
        //判断是否为空
        resp.setContentType("application/json;charset=utf-8");
        if(student1 != null) {
            //返回json格式
            BasicResultVO1<Student> resultVO = BasicResultVO1.success("查询成功，所有信息已返回",student1);
            resp.getWriter().write(JSON.toJSONString(resultVO));
        }else{
            //
            BasicResultVO1<Object> fail = BasicResultVO1.fail("操作失败，查无此人");
            resp.getWriter().write(JSON.toJSONString(fail));
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        this.doGet(req, resp);

    }
}





















