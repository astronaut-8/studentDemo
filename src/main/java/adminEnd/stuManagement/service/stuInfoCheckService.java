package adminEnd.stuManagement.service;
import adminEnd.stuManagement.entity.checkEntity;
import adminEnd.stuManagement.utils.*;
import adminEnd.stuManagement.Mapper.*;
import org.apache.ibatis.session.SqlSession;

import java.util.ArrayList;

public class stuInfoCheckService {
    public static ArrayList<checkEntity> getNewInfo(){
        try{
            SqlSession sqlSession = getSqlSession.getSession();
            checkInfo ci = sqlSession.getMapper(checkInfo.class);
            return ci.selectNew();
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    public static ArrayList<checkEntity> getOldInfo(){
        ArrayList<checkEntity> old = getNewInfo();
        ArrayList<checkEntity> novel = new ArrayList<>();
        try {
            SqlSession sqlSession = getSqlSession.getSession();
            checkInfo ci = sqlSession.getMapper(checkInfo.class);
            for (checkEntity temp : old) {
                novel.add(ci.selectOld(temp.getStuAlterAcc()));
            }
            return novel;
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    public static String updateStuInfo(String stuAlterAcc){
        try{
            SqlSession sqlSession = getSqlSession.getSession();
            checkInfo ci = sqlSession.getMapper(checkInfo.class);
            checkEntity temp = ci.getOld(stuAlterAcc);
            if (temp == null){
                sqlSession.close();
                return "none";
            }
            int resCheckInt = ci.updateCheckedInfo(temp);
            System.out.println(resCheckInt);
            if (resCheckInt == 0){
                return "not found";
            } else if (resCheckInt != 1) {
                return "fatal error";
            }
            int resDeleteInt = ci.deleteInfoRequest(temp.getStuAlterAcc());
            System.out.println(resDeleteInt);
            if (resDeleteInt != 1){
                return "fatal error";
            }

            sqlSession.commit();
            sqlSession.close();
            return "ok";

        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    public static void pass(String stuAcc){
        try{
            SqlSession sqlSession = getSqlSession.getSession();
            checkInfo ci = sqlSession.getMapper(checkInfo.class);
            ci.updatePass(stuAcc);
            sqlSession.commit();
            sqlSession.close();
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
        System.out.println(updateStuInfo("2024"));
    }
}
