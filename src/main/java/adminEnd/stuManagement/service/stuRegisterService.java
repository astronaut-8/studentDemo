package adminEnd.stuManagement.service;
import adminEnd.stuManagement.entity.*;
import adminEnd.stuManagement.Mapper.*;
import adminEnd.stuManagement.utils.*;
import org.apache.ibatis.session.SqlSession;

public class stuRegisterService {
    public static String registerStu(String stuAcc,String stuName){
        registerStu temp = new registerStu();
        temp.setStuAcc(stuAcc);
        temp.setStuName(stuName);
        try {
            SqlSession sqlSession = getSqlSession.getSession();
            studentRegister sr = sqlSession.getMapper(studentRegister.class);
            int[] res = sr.selectStuAcc(stuAcc);
            if (res.length != 0){
                return "repeat";
            }
            sr.addStu(temp);
            sqlSession.commit();
            sqlSession.close();
            if (temp.getStuId() > 0){
                return "ok";
            }else {
                return "error";
            }

        }catch (Exception e){
            throw new RuntimeException(e);
        }

    }
}
