package com.travelqa.tests;

import com.travelqa.core.BaseTest;
import com.travelqa.model.TravelModule;
import com.travelqa.pages.HomePage;
import com.travelqa.pages.SearchPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ValidationTests extends BaseTest {
    @Test
    public void missingOrigin() {
        SearchPage page = new HomePage(driver).openModule(TravelModule.TRAINS).destination("Mumbai").depart(TravelData.date(10));
        Assert.assertEquals(page.submitInvalid().error(), "Origin is required");
    }

    @Test
    public void missingDestination() {
        SearchPage page = new HomePage(driver).openModule(TravelModule.FLIGHTS).from("Delhi").depart(TravelData.date(10));
        Assert.assertEquals(page.submitInvalid().error(), "Destination is required");
    }

    @Test
    public void identicalCities() {
        SearchPage page = TravelData.populated(driver, TravelModule.BUSES, "Delhi");
        Assert.assertEquals(page.submitInvalid().error(), "Origin and destination must differ");
    }

    @Test
    public void invalidDate() {
        SearchPage page = TravelData.populated(driver, TravelModule.CABS, "Mumbai").depart("2026-02-31");
        Assert.assertEquals(page.submitInvalid().error(), "Enter a valid departure date");
    }

    @Test
    public void pastDate() {
        SearchPage page = TravelData.populated(driver, TravelModule.FLIGHTS, "Mumbai").depart(TravelData.date(-1));
        Assert.assertEquals(page.submitInvalid().error(), "Departure cannot be in the past");
    }

    @Test
    public void hotelInvalidCheckout() {
        SearchPage page = TravelData.populated(driver, TravelModule.HOTELS, "Mumbai").returnOn(TravelData.date(9));
        Assert.assertEquals(page.submitInvalid().error(), "Return date must be after departure");
    }

    @Test
    public void roundTripReturnRequired() {
        SearchPage page = TravelData.populated(driver, TravelModule.FLIGHTS, "Mumbai").tripType("roundtrip");
        Assert.assertEquals(page.submitInvalid().error(), "Return date must be after departure");
    }
}
