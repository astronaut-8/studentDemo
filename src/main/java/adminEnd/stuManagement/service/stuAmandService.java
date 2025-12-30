package adminEnd.stuManagement.service;

import org.apache.ibatis.session.SqlSession;
import adminEnd.stuManagement.utils.getSqlSession;
import adminEnd.stuManagement.Mapper.*;
public class stuAmandService {
    public static String studentInfoAmand(adminEnd.stuManagement.entity.amandStu temp){
        try{
            SqlSession sqlSession = getSqlSession.getSession();
            amandStu as = sqlSession.getMapper(amandStu.class);
            int res = as.updateInfo(temp);
            sqlSession.commit();
            sqlSession.close();
            switch (res){
                case 1:
                    return "ok";
                    //break;
                case 0:
                    return "none";
                    //break;
                default:
                    return "error";
            }

        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    /*public static void main(String[] args) {
        adminEnd.stuManagement.entity.amandStu temp = new adminEnd.stuManagement.entity.amandStu();

        temp.setStuAwards("are you  ?");
        temp.setStuCollege("math!!!");
        temp.setStuDirection("c++");
        temp.setStuJob("love");
        temp.setStuAcc("2024");
        System.out.println(studentInfoAmand(temp));
    }*/
}
