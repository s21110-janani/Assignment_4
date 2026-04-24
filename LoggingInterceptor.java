package com.university.interceptor;

import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class LoggingInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) {

        String uri = request.getRequestURI();
        String method = request.getMethod();

        if (uri.contains("/login") && method.equalsIgnoreCase("POST")) {
            System.out.println("Login attempt detected.");
        }

        if (uri.contains("/register")) {
            System.out.println("Course registration attempt detected.");
        }

        System.out.println("Request URL: " + uri);

        return true;
    }
}