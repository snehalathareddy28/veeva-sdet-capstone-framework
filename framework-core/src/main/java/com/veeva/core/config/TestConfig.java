package com.veeva.core.config;

public class TestConfig {
    private final String browser;
    private final String baseUrl;
    private final int timeoutSeconds;
    private final boolean headless;

    private TestConfig(Builder builder) {
        this.browser = builder.browser;
        this.baseUrl = builder.baseUrl;
        this.timeoutSeconds = builder.timeoutSeconds;
        this.headless = builder.headless;
    }

    public String getBrowser() { return browser; }
    public String getBaseUrl() { return baseUrl; }
    public int getTimeoutSeconds() { return timeoutSeconds; }
    public boolean isHeadless() { return headless; }

    public static class Builder {
        private String browser = "chrome";
        private String baseUrl;
        private int timeoutSeconds = 15;
        private boolean headless = false;

        public Builder setBrowser(String browser) { this.browser = browser; return this; }
        public Builder setBaseUrl(String baseUrl) { this.baseUrl = baseUrl; return this; }
        public Builder setTimeoutSeconds(int timeoutSeconds) { this.timeoutSeconds = timeoutSeconds; return this; }
        public Builder setHeadless(boolean headless) { this.headless = headless; return this; }

        public TestConfig build() {
            return new TestConfig(this);
        }
    }
}
