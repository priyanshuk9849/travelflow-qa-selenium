package com.travelqa.core;

import java.net.URI;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

public abstract class BaseTest {
    private static FixtureServer fixture;
    protected WebDriver driver;
    protected String baseUrl;

    @BeforeSuite(alwaysRun = true)
    public void startFixture() throws Exception {
        String target = Config.get("baseUrl");
        if (!target.isBlank()) {
            URI uri = URI.create(target);
            if (!Config.flag("authorizedStaging") || !uri.getScheme().equals("https") || uri.getHost() == null
                    || uri.getHost().equalsIgnoreCase("makemytrip.com")
                    || uri.getHost().toLowerCase().endsWith(".makemytrip.com")) {
                throw new IllegalArgumentException("Only an expressly authorized HTTPS staging target is supported; production MakeMyTrip is disabled");
            }
            return;
        }
        if (fixture == null) fixture = new FixtureServer();
    }

    @BeforeMethod(alwaysRun = true)
    public void setup() {
        baseUrl = Config.get("baseUrl");
        if (baseUrl.isBlank()) baseUrl = fixture.url();
        driver = DriverFactory.create();
        driver.get(baseUrl);
    }

    @AfterMethod(alwaysRun = true)
    public void cleanup(ITestResult result) {
        if (driver == null) return;
        try {
            if (!result.isSuccess()) EvidenceListener.capture(driver, result);
        } finally {
            driver.quit();
            driver = null;
        }
    }

    @AfterSuite(alwaysRun = true)
    public void stopFixture() {
        if (fixture != null) {
            fixture.close();
            fixture = null;
        }
    }
}
