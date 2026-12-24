package com.travelqa.core;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.UUID;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

public final class EvidenceListener implements ITestListener {
    public static void capture(WebDriver driver, ITestResult result) {
        try {
            Path directory = Path.of("target", "screenshots");
            Files.createDirectories(directory);
            String name = result.getMethod().getMethodName().replaceAll("[^a-zA-Z0-9_-]", "_") + "-" + UUID.randomUUID();
            Files.write(directory.resolve(name + ".png"), ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES));
            Files.writeString(directory.resolve(name + ".txt"), "Time: " + Instant.now() + System.lineSeparator() +
                    "Test: " + result.getMethod().getQualifiedName() + System.lineSeparator() +
                    "URL: " + driver.getCurrentUrl() + System.lineSeparator() +
                    "Failure: " + String.valueOf(result.getThrowable()));
        } catch (Exception e) {
            System.err.println("Evidence capture unavailable: " + e.getClass().getSimpleName());
        }
    }
}
