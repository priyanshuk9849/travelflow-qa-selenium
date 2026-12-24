package com.travelqa.pages;

import org.openqa.selenium.WebDriver;

public final class SearchPage extends BasePage {
    public SearchPage(WebDriver driver) { super(driver); }

    public String moduleTitle() { return text(id("moduleTitle")); }
    public SearchPage from(String city) { type(id("from"), city); return this; }
    public SearchPage destination(String city) { type(id("destination"), city); return this; }
    public SearchPage depart(String date) { type(id("departure"), date); return this; }
    public SearchPage returnOn(String date) { type(id("returnDate"), date); return this; }
    public SearchPage travellers(String count) { select(id("travellers"), count); return this; }
    public SearchPage tripType(String type) { select(id("tripType"), type); return this; }
    public SearchPage swap() { click(id("swap")); return this; }
    public String source() { return value(id("from")); }
    public String destination() { return value(id("destination")); }
    public String travellerCount() { return value(id("travellers")); }
    public String error() { return text(id("error")); }
    public boolean fromVisible() { return displayed(id("from")); }
    public ResultsPage search() { click(id("search")); return new ResultsPage(driver); }
    public SearchPage submitInvalid() { click(id("search")); return this; }
}
