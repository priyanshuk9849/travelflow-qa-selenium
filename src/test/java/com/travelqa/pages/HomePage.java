package com.travelqa.pages;

import com.travelqa.model.TravelModule;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public final class HomePage extends BasePage {
    public HomePage(WebDriver driver) { super(driver); }

    public String title() { return text(id("appTitle")); }

    public SearchPage openModule(TravelModule module) {
        click(By.cssSelector("[data-module='" + module.name() + "']"));
        wait.until(d -> text(id("moduleTitle")).equals(module.label()));
        return new SearchPage(driver);
    }

    public AccountPage openAccount() {
        click(id("loginOpen"));
        return new AccountPage(driver);
    }

    public boolean hasModule(TravelModule module) {
        return displayed(By.cssSelector("[data-module='" + module.name() + "']"));
    }
}
