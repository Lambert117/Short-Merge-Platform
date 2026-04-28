package com.shortdrama.storyvideo.security;

import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Component
public class CurrentUserProvider {

    public Long currentUserId() {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes == null) {
            throw new IllegalStateException("当前请求上下文不存在");
        }
        String rawUserId = attributes.getRequest().getHeader("X-User-Id");
        if (rawUserId == null || rawUserId.isBlank()) {
            throw new IllegalArgumentException("缺少 X-User-Id 请求头");
        }
        return Long.parseLong(rawUserId);
    }
}
