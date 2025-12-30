package studentEnd.infoRelated.Controller.passwordSet;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import studentEnd.infoRelated.entity.Student;
import studentEnd.infoRelated.service.ChangePasswordService;
import studentEnd.login.utils.BasicResultVO;
import studentEnd.login.utils.JsonCatch;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/student/passwordSet")
public class ChangePasswordController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        this.doPost(req, resp);
    }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        JSONObject jsonObject = JsonCatch.getJson(req);

        /*if (jsonObject == null) {
            resp.setContentType("application/json;charset=utf-8");
            BasicResultVO<Student> resultVO = BasicResultVO.fail("Invalid JSON data");
            resp.getWriter().write(JSON.toJSONString(resultVO));
            return;
        }*/
        String stuAcc = jsonObject.getString("stuAcc");
        String oldPassword = jsonObject.getString("oldPassword");
        String newPassword1 = jsonObject.getString("newPassword1");
        String newPassword2 = jsonObject.getString("newPassword2");


        if(oldPassword == null || newPassword1 == null || newPassword2 == null){
            resp.setContentType("application/json;charset=utf-8");
            BasicResultVO<Student> resultVO = BasicResultVO.fail("参数不完整");
            resp.getWriter().write(JSON.toJSONString(resultVO));

            return;
        }
        ChangePasswordService changePasswordService = new ChangePasswordService();
        // 检查旧密码
        if(!changePasswordService.CheckPassword(stuAcc,oldPassword)){
            resp.setContentType("application/json;charset=utf-8");
            BasicResultVO<Student> resultVO = BasicResultVO.fail("旧密码错误");
            resp.getWriter().write(JSON.toJSONString(resultVO));

            return;
        }

        // 检查新密码
        if(!newPassword1.equals(newPassword2)){
            resp.setContentType("application/json;charset=utf-8");
            BasicResultVO<Student> resultVO = BasicResultVO.fail("两次输入的新密码不一致");
            resp.getWriter().write(JSON.toJSONString(resultVO));

            return;
        }

        // 更新数据库密码
        if (!changePasswordService.ChangePassword(oldPassword,stuAcc,newPassword1)){
            resp.setContentType("application/json;charset=utf-8");

            BasicResultVO<Student> resultVO = BasicResultVO.success("密码修改成功");
            resp.getWriter().write(JSON.toJSONString(resultVO));

        }

    }
}





