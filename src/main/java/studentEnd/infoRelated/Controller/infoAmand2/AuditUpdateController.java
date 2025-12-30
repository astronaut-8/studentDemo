package studentEnd.infoRelated.Controller.infoAmand2;

import com.alibaba.fastjson.JSON;
import studentEnd.infoRelated.entity.StuAlter;
import studentEnd.infoRelated.utils.BasicResultVO1;
import studentEnd.infoRelated.service.AuditUpdateService;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;


@WebServlet("/student/infoAmand2")
public class AuditUpdateController extends HttpServlet {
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
        StuAlter stuAlter = JSON.parseObject(jsonString, StuAlter.class);
        String account = stuAlter.getStuAlterAcc();
        if(account == "" || account == null){
            resp.setContentType("application/json;charset=utf-8");
            BasicResultVO1<Object> fail = BasicResultVO1.fail("账号为空，请重新输入");
            resp.getWriter().write(JSON.toJSONString(fail));
        }else{

            //调用方法
            AuditUpdateService auditUpdateService = new AuditUpdateService();
            auditUpdateService.updatePass(account);
            //判断是否多次提交
            StuAlter stuAlter1 = auditUpdateService.forEach(stuAlter);
            if(stuAlter1 != null){
                resp.setContentType("application/json;charset=utf-8");
                int i = auditUpdateService.cover(stuAlter);
                if(i>0){
                    //返回json数据
                    BasicResultVO1<Void> resultVO = BasicResultVO1.success("原先信息已被覆盖");
                    resp.getWriter().write(JSON.toJSONString(resultVO));
                }else{
                    BasicResultVO1<Object> resultVO = BasicResultVO1.fail("操作失败，原先信息未被覆盖");
                    resp.getWriter().write(JSON.toJSONString(resultVO));
                }
            }else{
                resp.setContentType("application/json;charset=utf-8");
                int flag = auditUpdateService.AuditUpdate(stuAlter);
                if(flag > 0){
                    //返回json数据
                    BasicResultVO1<Void> resultVO = BasicResultVO1.success("信息提交成功");
                    resp.getWriter().write(JSON.toJSONString(resultVO));
                }else {
                    BasicResultVO1<Object> resultVO = BasicResultVO1.fail("信息提交失败");
                    resp.getWriter().write(JSON.toJSONString(resultVO));
                }
            }
        }
    }
}























