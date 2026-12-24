package com.travelqa.tests;

import com.travelqa.core.BaseTest;
import com.travelqa.model.TravelModule;
import com.travelqa.pages.HomePage;
import com.travelqa.pages.ResultsPage;
import com.travelqa.pages.SearchPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchTests extends BaseTest {
    @Test(dataProvider = "modules", dataProviderClass = TravelData.class)
    public void validSearch(TravelModule module) {
        ResultsPage results = TravelData.results(driver, module);
        Assert.assertTrue(results.heading().contains("Mumbai"));
        Assert.assertTrue(results.heading().contains(module.label()));
        Assert.assertEquals(results.count(), "3 options");
    }

    @Test
    public void roundTripFlightSearch() {
        SearchPage page = TravelData.populated(driver, TravelModule.FLIGHTS, "Mumbai");
        page.tripType("roundtrip").returnOn(TravelData.date(14));
        Assert.assertEquals(page.search().count(), "3 options");
    }

    @Test
    public void swapFlightCities() {
        SearchPage page = TravelData.populated(driver, TravelModule.FLIGHTS, "Mumbai").swap();
        Assert.assertEquals(page.source(), "Mumbai");
        Assert.assertEquals(page.destination(), "Delhi");
    }

    @Test
    public void travellerSelection() {
        SearchPage page = new HomePage(driver).openModule(TravelModule.HOTELS).travellers("4");
        Assert.assertEquals(page.travellerCount(), "4");
    }

    @Test
    public void noAvailabilityIsExplicit() {
        ResultsPage results = TravelData.populated(driver, TravelModule.BUSES, "unavailable").search();
        Assert.assertEquals(results.count(), "0 options");
        Assert.assertTrue(results.prices().isEmpty());
    }
}
