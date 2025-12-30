package adminEnd.register.service;

import adminEnd.register.Mapper.registerMapper;
import adminEnd.register.entity.admin;
import adminEnd.register.utils.getSqlSession;
import org.apache.ibatis.session.SqlSession;

import java.io.IOException;

public class registerService {
    /**
     *
     * @param admin 管理端对象
     * @return 返回数据库查询结果,发现账号已被注册或密匙已被使用则返回error，若以上条件满足在数据库中生成新管理端账户并修改密匙使用情况
     */
    public static String getPass(admin admin){
            try {
                SqlSession sqlSession = getSqlSession.getSession();
                registerMapper registerMapper  = sqlSession.getMapper(registerMapper.class);

                //判断是否存在账户
                String[] selectAdminByAcc = registerMapper.selectAdminByAcc(admin.getAdmAcc());
                if (selectAdminByAcc.length != 0){
                    return "error";
                }

                //将管理员数据录入
                registerMapper.insertAdmin(
                        admin.getAdmAcc(),
                        admin.getAdmPassword(),
                        admin.getAdmKey(),
                        admin.getAdmName(),
                        admin.getAdmAge(),
                        admin.getAdmSex(),
                        admin.getAdmCollege(),
                        admin.getAdmDirection(),
                        admin.getAdmJob()
                );

                sqlSession.commit();
                sqlSession.close();
                return "1";
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
    }

}
