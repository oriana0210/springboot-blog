package com.jia.springboot1.interceptor;

import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class LoginInterceptor implements HandlerInterceptor {

    //拦截器的作用：在用户访问某个请求之前，先执行拦截器的preHandle方法
    //previous：之前的
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 判断用户有没有登录
        // 如果登录了，就放行
        // 如果没有登录，就跳转到登录页面
        HttpSession session = request.getSession();
        Object user = session.getAttribute("user");
        if (user == null) {
            //没有登录 跳转到登录页面
            response.sendRedirect("/user/toLogin");
            return false;
        } else {
            //已经登录
            return true;
        }
    }
}