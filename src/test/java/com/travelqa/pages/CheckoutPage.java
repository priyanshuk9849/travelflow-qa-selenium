package com.travelqa.pages;

import org.openqa.selenium.WebDriver;

public final class CheckoutPage extends BasePage {
    public CheckoutPage(WebDriver driver) { super(driver); }

    public CheckoutPage traveller(String name, String email) {
        type(id("travellerName"), name);
        type(id("travellerEmail"), email);
        return this;
    }

    public CheckoutPage payment() { select(id("paymentMode"), "test"); return this; }
    public CheckoutPage acceptTerms() { click(id("acceptTerms")); return this; }
    public CheckoutPage submit() { click(id("confirmBooking")); return this; }
    public String error() { return text(id("bookingError")); }
    public String reference() { return text(id("bookingReference")); }
    public String status() { return text(id("bookingStatus")); }
    public CheckoutPage cancel() { click(id("cancelBooking")); return this; }
    public String trips() { click(id("myTrips")); return text(id("tripsText")); }
}
