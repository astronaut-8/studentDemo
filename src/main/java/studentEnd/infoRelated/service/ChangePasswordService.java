package studentEnd.infoRelated.service;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import studentEnd.infoRelated.Mapper.ChangePasswordMapper;
import studentEnd.infoRelated.entity.Student;
import studentEnd.infoRelated.utils.SqlSessionFactoryUtils;



public class ChangePasswordService {

    SqlSessionFactory factory = SqlSessionFactoryUtils.getSqlSessionFactory();

    //调用ChangePasswordMapper.selectByOldPassword()
    //修改功能
    public boolean CheckPassword(String stuAcc, String oldPassword){
        //2. 获取SqlSession
        SqlSession sqlSession = factory.openSession();
        //3. 获取ChangePasswordMapper
        ChangePasswordMapper mapper = sqlSession.getMapper(ChangePasswordMapper.class);

        //4. 调用方法
        Student student = mapper.selectByOldPassword(stuAcc);
        // 比对密码
        boolean matched = oldPassword.equals(student.getStuPassword());
        sqlSession.close();

        return matched;
    }





    public boolean ChangePassword(String oldPassword,String stuAcc,String newPassword1) {
        //2. 获取SqlSession
        SqlSession sqlSession = factory.openSession(true);
        //3. 获取ChangePasswordMapper
        ChangePasswordMapper mapper = sqlSession.getMapper(ChangePasswordMapper.class);
        mapper.setPassword(stuAcc,newPassword1);


    return newPassword1.equals(oldPassword);}


}
