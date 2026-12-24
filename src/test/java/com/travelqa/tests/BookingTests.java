package com.travelqa.tests;

import com.travelqa.core.BaseTest;
import com.travelqa.model.TravelModule;
import com.travelqa.pages.CheckoutPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BookingTests extends BaseTest {
    @Test(dataProvider = "bookingModules", dataProviderClass = TravelData.class)
    public void endToEndPracticeBookingAndCancellation(TravelModule module) {
        CheckoutPage checkout = TravelData.results(driver, module).openFirstDetails().checkout();
        checkout.traveller("Practice User", "qa@example.invalid").payment().acceptTerms().submit();
        String ref = checkout.reference();
        Assert.assertTrue(ref.startsWith("QA-"));
        Assert.assertEquals(checkout.status(), "CONFIRMED");
        Assert.assertTrue(checkout.trips().contains(ref));
        checkout.cancel();
        Assert.assertEquals(checkout.status(), "CANCELLED");
        driver.navigate().refresh();
        Assert.assertTrue(checkout.trips().contains("CANCELLED"));
    }

    @Test
    public void checkoutMissingTraveller() {
        CheckoutPage checkout = TravelData.results(driver, TravelModule.HOTELS).openFirstDetails().checkout();
        checkout.submit();
        Assert.assertEquals(checkout.error(), "Traveller name is required");
    }

    @Test
    public void checkoutInvalidEmail() {
        CheckoutPage checkout = TravelData.results(driver, TravelModule.FLIGHTS).openFirstDetails().checkout();
        checkout.traveller("Practice User", "invalid").submit();
        Assert.assertEquals(checkout.error(), "Valid email is required");
    }

    @Test
    public void checkoutPaymentRequired() {
        CheckoutPage checkout = TravelData.results(driver, TravelModule.TRAINS).openFirstDetails().checkout();
        checkout.traveller("Practice User", "qa@example.invalid").submit();
        Assert.assertEquals(checkout.error(), "Choose test payment");
    }

    @Test
    public void checkoutTermsRequired() {
        CheckoutPage checkout = TravelData.results(driver, TravelModule.BUSES).openFirstDetails().checkout();
        checkout.traveller("Practice User", "qa@example.invalid").payment().submit();
        Assert.assertEquals(checkout.error(), "Accept practice terms");
    }
}
