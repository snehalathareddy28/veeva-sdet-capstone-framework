package com.veeva.ui.hooks;

import com.veeva.core.config.ConfigurationManager;
import com.veeva.core.config.TestConfig;
import com.veeva.core.driver.DriverFactory;
import com.veeva.core.utils.ScreenshotUtil;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {
    @Before
    public void setUp() {
        ConfigurationManager cfg = ConfigurationManager.getInstance();
        TestConfig testConfig = new TestConfig.Builder()
                .setBrowser(cfg.get("browser"))
                .setBaseUrl(cfg.get("baseUrl"))
                .setTimeoutSeconds(Integer.parseInt(cfg.get("timeout")))
                .setHeadless(Boolean.parseBoolean(cfg.getOrDefault("headless", "false")))
                .build();

        DriverFactory.initDriver(testConfig);
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            byte[] screenshot = ScreenshotUtil.captureScreenshotBytes();
            scenario.attach(screenshot, "image/png", scenario.getName());
        }
        DriverFactory.quitDriver();
    }
}
