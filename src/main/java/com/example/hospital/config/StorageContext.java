package com.example.hospital.config;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

    @Component
    public class StorageContext {
        public static final String SESSION_KEY = "STORAGE_MODE";
        private String overrideMode = null;

        public void setOverrideMode(String mode) {
            this.overrideMode = mode;
        }

        public String getCurrentMode() {
            if (overrideMode != null) {
                return overrideMode;
            }
            ServletRequestAttributes attr = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            if (attr != null) {
                HttpSession session = attr.getRequest().getSession(false);
                if (session != null && session.getAttribute(SESSION_KEY) != null) {
                    return session.getAttribute(SESSION_KEY).toString();
                }
            }
            return "file";
        }
    }

