package com.hmdp.utils;

import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class LoginInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //判断是否需要拦截（TreadLocal中是否有用户）
        if (UserHolder.getUser() == null) {
            //不存在，拦截，返回 401 状态拦截码
            response.setStatus(401);
            return false;
        }
        //有用户，放行
        return true;
    }
}
