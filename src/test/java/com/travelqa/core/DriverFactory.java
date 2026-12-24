package com.travelqa.core;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import java.io.File;

public final class DriverFactory {
    private DriverFactory() {}

    public static WebDriver create() {
        WebDriver driver;
        String browser = Config.get("browser");
        boolean headless = Config.flag("headless");
        if (browser.equalsIgnoreCase("chrome")) {
            ChromeOptions options = new ChromeOptions();
            if (headless) options.addArguments("--headless=new");
            options.addArguments("--window-size=" + Config.number("windowWidth") + "," + Config.number("windowHeight"));
            options.addArguments("--disable-dev-shm-usage");
            String binary = Config.get("chromeBinary");
            if (!binary.isBlank()) options.setBinary(binary);
            String executable = Config.get("chromeDriver");
            if (executable.isBlank()) driver = new ChromeDriver(options);
            else driver = new ChromeDriver(new ChromeDriverService.Builder().usingDriverExecutable(new File(executable)).build(), options);
        } else if (browser.equalsIgnoreCase("firefox")) {
            FirefoxOptions options = new FirefoxOptions();
            if (headless) options.addArguments("-headless");
            driver = new FirefoxDriver(options);
        } else throw new IllegalArgumentException("Unsupported browser: " + browser);
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(25));
        return driver;
    }
}
