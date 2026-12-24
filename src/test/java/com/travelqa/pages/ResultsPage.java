package com.travelqa.pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public final class ResultsPage extends BasePage {
    public ResultsPage(WebDriver driver) { super(driver); }

    public String heading() { return text(id("resultsHeading")); }
    public String count() { return text(id("resultCount")); }
    public List<Integer> prices() {
        visible(id("results"));
        return driver.findElements(By.cssSelector("#resultItems [data-price]")).stream()
                .map(x -> Integer.parseInt(x.getDomAttribute("data-price"))).toList();
    }
    public ResultsPage sort(String order) { select(id("sort"), order); return this; }
    public ResultsPage filter(String category) { select(id("filter"), category); return this; }
    public String firstCategory() { return visible(By.cssSelector("#resultItems [data-category]")).getDomAttribute("data-category"); }
    public ResultsPage openFirstDetails() { click(By.cssSelector("#resultItems .details")); return this; }
    public CheckoutPage checkout() { click(id("continueBooking")); return new CheckoutPage(driver); }
    public String detailHeading() { return text(id("detailTitle")); }
    public String detailPrice() { return text(id("detailPrice")); }
    public ResultsPage closeDetails() { click(id("detailClose")); return this; }
    public boolean detailsVisible() { return displayed(id("detail")); }
}
