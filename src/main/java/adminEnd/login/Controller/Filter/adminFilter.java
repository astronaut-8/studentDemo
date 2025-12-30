package adminEnd.login.Controller.Filter;

import adminEnd.infoRelease.service.filterService;//给filter换了个位子，导了原路径的service
import adminEnd.infoRelease.utils.jsonReturn;
import com.alibaba.fastjson.JSONObject;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebFilter("/admin/*")
public class adminFilter implements Filter {
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("$ administrator $一次拦截工作开始!");
    }

    /**
     *
     * @param servletRequest req
     * @param servletResponse resp
     * @param filterChain filterChain
     * @throws IOException io
     * @throws ServletException ex
     * 放行基本请求，其他请求在token合法后放行
     */
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {


        HttpServletRequest req = (HttpServletRequest) servletRequest;
        HttpServletResponse resp = (HttpServletResponse) servletResponse;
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

        String url = req.getRequestURI().toString();
        String[] basicUrls = {"/admin/Login","/admin/passwordForget"};
        for (String basicUrl:basicUrls) {
            if (url.contains(basicUrl)) {
                filterChain.doFilter(servletRequest, servletResponse);
                return;
            }
        }
        // 获取请求中的token
        String token = req.getHeader("Authorization");
        if (token != null && filterService.searchToken(token)){
            filterChain.doFilter(servletRequest,servletResponse);
        }else{
            resp.setContentType("application/json; charset=UTF-8");
            PrintWriter out = resp.getWriter();
            JSONObject respJson = jsonReturn.returnJson("401","管理端未登录");
            out.println(respJson);
        }

    }

    @Override
    public void destroy() {
        System.out.println("destroy");
    }
}
