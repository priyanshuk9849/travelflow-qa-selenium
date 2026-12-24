package com.travelqa.pages;

import com.travelqa.core.Config;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.Select;

public abstract class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(Config.number("timeoutSeconds")));
    }

    protected WebElement visible(By by) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(by));
    }

    protected void click(By by) {
        wait.until(ExpectedConditions.elementToBeClickable(by)).click();
    }

    protected void type(By by, String value) {
        WebElement field = visible(by);
        field.clear();
        field.sendKeys(value);
    }

    protected void select(By by, String value) {
        new Select(visible(by)).selectByValue(value);
    }

    protected String text(By by) {
        return visible(by).getText();
    }

    protected String value(By by) {
        return visible(by).getDomProperty("value");
    }

    protected boolean displayed(By by) {
        return driver.findElements(by).stream().anyMatch(WebElement::isDisplayed);
    }

    protected By id(String id) { return By.id(id); }
}
