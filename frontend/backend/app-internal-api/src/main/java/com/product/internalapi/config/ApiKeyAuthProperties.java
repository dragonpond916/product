package com.product.internalapi.config;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.util.AntPathMatcher;

@ConfigurationProperties(prefix = "apikeyauth")
public class ApiKeyAuthProperties {

    private final AntPathMatcher pathMatcher = new AntPathMatcher();

    private boolean enable;

    private Map<String, Channel> channel = new LinkedHashMap<>();

    public boolean isEnable() {
        return enable;
    }

    public void setEnable(boolean enable) {
        this.enable = enable;
    }

    public Map<String, Channel> getChannel() {
        return channel;
    }

    public void setChannel(Map<String, Channel> channel) {
        this.channel = channel;
    }

    public boolean requiresAuthentication(String requestPath) {
        if (!enable) {
            return false;
        }

        for (Channel candidate : channel.values()) {
            if (candidate.isEnabled() && candidate.matches(requestPath, pathMatcher)) {
                return true;
            }
        }

        return false;
    }

    public static class Channel {

        private boolean enabled;

        private String authKey;

        private List<String> paths = new ArrayList<>();

        public boolean isEnabled() {
            return enabled;
        }

        public void setEnabled(boolean enabled) {
            this.enabled = enabled;
        }

        public String getAuthKey() {
            return authKey;
        }

        public void setAuthKey(String authKey) {
            this.authKey = authKey;
        }

        public List<String> getPaths() {
            return paths;
        }

        public void setPaths(List<String> paths) {
            this.paths = paths;
        }

        public boolean matches(String requestPath, AntPathMatcher pathMatcher) {
            for (String path : paths) {
                if (pathMatcher.match(path, requestPath)) {
                    return true;
                }
            }

            return false;
        }
    }
}
