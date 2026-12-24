package com.travelqa.tests;

import com.travelqa.core.BaseTest;
import com.travelqa.model.TravelModule;
import com.travelqa.pages.ResultsPage;
import java.util.List;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ResultsTests extends BaseTest {
    @Test
    public void sortAscending() {
        ResultsPage page = TravelData.results(driver, TravelModule.FLIGHTS).sort("low");
        Assert.assertEquals(page.prices(), List.of(2900,4200,6800));
    }

    @Test
    public void sortDescending() {
        ResultsPage page = TravelData.results(driver, TravelModule.HOTELS).sort("high");
        Assert.assertEquals(page.prices(), List.of(6800,4200,2900));
    }

    @Test
    public void filterPremium() {
        ResultsPage page = TravelData.results(driver, TravelModule.TRAINS).filter("premium");
        Assert.assertEquals(page.count(), "1 options");
        Assert.assertEquals(page.firstCategory(), "premium");
    }

    @Test
    public void filterReset() {
        ResultsPage page = TravelData.results(driver, TravelModule.BUSES).filter("standard").filter("all");
        Assert.assertEquals(page.count(), "3 options");
    }

    @Test
    public void detailMatchesPriceAndCloses() {
        ResultsPage page = TravelData.results(driver, TravelModule.CABS).sort("low").openFirstDetails();
        Assert.assertEquals(page.detailHeading(), "Flexible option");
        Assert.assertEquals(page.detailPrice(), "₹2900");
        page.closeDetails();
        Assert.assertFalse(page.detailsVisible());
    }
}
