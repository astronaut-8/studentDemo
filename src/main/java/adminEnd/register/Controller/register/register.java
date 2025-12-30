package adminEnd.register.Controller.register;

import adminEnd.register.entity.admin;
import adminEnd.register.service.registerKeyService;
import adminEnd.register.service.registerService;
import adminEnd.register.utils.jsonCatch;
import adminEnd.register.utils.jsonReturn;
import com.alibaba.fastjson.JSONObject;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;


@WebServlet("/admin/register")
public class register extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        //获取前端json
        JSONObject reqJson = jsonCatch.getJson(req);

        //生成密匙,保证不重复
        String key;
        do {
            // 生成一个随机整数
            Random random = new Random();
            int randomInt = random.nextInt(99999998)+1;
            key = Integer.toString(randomInt);
        }while (registerKeyService.checkKey(key).equals("0"));


        //存入对象对应值
        admin admin = new admin();
        admin.setAdmAcc(reqJson.getString("admAcc"));
        admin.setAdmPassword(reqJson.getString("admPassword"));
        admin.setAdmKey(key);
        admin.setAdmName(reqJson.getString("admName"));
        admin.setAdmAge(reqJson.getString("admAge"));
        admin.setAdmSex(reqJson.getString("admSex"));
        admin.setAdmCollege(reqJson.getString("admCollege"));
        admin.setAdmDirection(reqJson.getString("admDirection"));
        admin.setAdmJob(reqJson.getString("admJob"));

        //接入service开始注册,返回结果
        String reg = registerService.getPass(admin);
        resp.setContentType("application/json; charset=UTF-8");
        PrintWriter out = resp.getWriter();
        JSONObject respJson;

        if (reg.equals("error")){
            respJson = jsonReturn.returnJson("404","账号重复");
        }else {
            respJson = jsonReturn.returnJson("ok","管理端注册成功");
            respJson.put("admKey",key);
        }
        out.println(respJson);
    }
}
