package com.example.scheduler.common;

import com.example.scheduler.common.exception.UnauthorizedException;

import jakarta.servlet.http.HttpSession;
import lombok.NoArgsConstructor;

@NoArgsConstructor 
public class SessionUtil {
    public static final String LOGIN_USER_ID = "loginUserId";

    public static Integer getLoginUserId(HttpSession session) {
        if (session == null) {
            throw new UnauthorizedException("로그인이 필요합니다.");
        }
        Integer loginUserId = (Integer) session.getAttribute(LOGIN_USER_ID);
        if (loginUserId == null) {
            throw new UnauthorizedException("로그인이 필요합니다.");
        }
        return loginUserId;
    }
}
