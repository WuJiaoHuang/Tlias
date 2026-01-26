package org.wujiaohuang.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.wujiaohuang.utils.JwtUtils;

import java.io.IOException;

@Slf4j
//@WebFilter(urlPatterns = "/*")
public class TokenFilter implements Filter {
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        Filter.super.init(filterConfig);
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        //1.获取到请求路径
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse)servletResponse;
        String requestURI = request.getRequestURI();
        //判断是否是登录请求，如果路径中包含/login,说明是登录操作，放行
        if(requestURI.contains("/login")){
            log.info("登录请求，放行");
            filterChain.doFilter(request,response);
            return;
        }
        //获取请求头中的token
        String token = request.getHeader("token");
        //判断token是否存在，如果不存在，说明用户没有登录，返回错误信息(响应401状态码)
        if(token==null || token.isEmpty() ){
            log.info("令牌为空，响应401");
            response.setStatus(401);
            return;
        }
        //如果token存在，校验token,如果校验错误，返回错误信息(响应401状态码)
        try{
            JwtUtils.parseToken(token);
        }catch(Exception e){
            log.info("令牌非法，响应401");
            response.setStatus(401);
            return;
        }
        //校验通过，放行
        log.info("令牌合法，放行");
        filterChain.doFilter(request,response);
    }

    @Override
    public void destroy() {
        Filter.super.destroy();
    }
}
