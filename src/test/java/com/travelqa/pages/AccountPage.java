package com.travelqa.pages;

import org.openqa.selenium.WebDriver;

public final class AccountPage extends BasePage {
    public AccountPage(WebDriver driver) { super(driver); }

    public AccountPage mobile(String number) { type(id("mobile"), number); return this; }
    public AccountPage validate() { click(id("loginValidate")); return this; }
    public String message() { return text(id("loginMessage")); }
    public void close() { click(id("loginClose")); }
    public boolean open() { return displayed(id("loginModal")); }
}
