package com.example.constructionscm.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * 案件で認証方式が未指定のため、X-Mock-Role を受け取る簡易 role mock。
 * 認可処理ではなく UI・API 接続確認専用であり、本番利用を意図しない。
 */
@Component
public class MockRoleInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String role = request.getHeader("X-Mock-Role");
        response.setHeader("X-Effective-Mock-Role", role == null || role.isBlank() ? "OPERATOR" : role);
        return true;
    }
}

