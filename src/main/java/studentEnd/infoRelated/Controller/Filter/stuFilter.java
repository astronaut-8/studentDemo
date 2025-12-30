package studentEnd.infoRelated.Controller.Filter;

import com.alibaba.fastjson.JSON;
import studentEnd.infoRelated.entity.Student;
import studentEnd.infoRelated.service.StuFilterServlet;
import studentEnd.login.utils.BasicResultVO;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebFilter("/student/*")
public class stuFilter implements Filter {
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("$ student $ 一次拦截工作开始!");
    }

    @Override
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain)
            throws IOException, ServletException {


        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = getHttpServletResponse((HttpServletResponse) resp);


        String url = ((HttpServletRequest) req).getRequestURI();
        String[] basicUrl = {"/student/Login","/student/info","/student/passwordForget"};
        //如果请求url一样就放行
        for (String urlTemp : basicUrl){
            if (url.contains(urlTemp)){
                chain.doFilter(req, resp);
                return;
            }
        }

        // 获取请求头中的Token
        String token = request.getHeader("Authorization");
        resp.setContentType("application/json;charset = UTF-8");
        StuFilterServlet stuFilterServlet = new StuFilterServlet();
        if(token != null && stuFilterServlet.CheckToken(token)) {
            // 验证Token

            chain.doFilter(req, resp);
        } else {
                // Token无效
                BasicResultVO<Student> resultVO = BasicResultVO.fail("学生端未登录");
                resp.getWriter().write(JSON.toJSONString(resultVO));
        }



    }

    private boolean validateToken(String token) {
        // 从缓存或数据库中查询Token
        StuFilterServlet stuFilterServlet = new StuFilterServlet();



        return stuFilterServlet.CheckToken(token);
    }


    private static HttpServletResponse getHttpServletResponse(HttpServletResponse servletResponse) {
        HttpServletResponse resp = servletResponse;
        /* 允许跨域的主机地址 */
        resp.setHeader("Access-Control-Allow-Origin", "*");
        /* 允许跨域的请求方法GET, POST, HEAD 等 */
        resp.setHeader("Access-Control-Allow-Methods", "*");
        /* 重新预检验跨域的缓存时间 (s) */
        resp.setHeader("Access-Control-Max-Age", "4200");
        /* 允许跨域的请求头 */
        resp.setHeader("Access-Control-Allow-Headers", "*");
        /* 是否携带cookie */
        resp.setHeader("Access-Control-Allow-Credentials", "true");
        return resp;
    }

    @Override
    public void destroy() {
        System.out.println("destroy");
    }
}
