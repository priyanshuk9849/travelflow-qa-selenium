package com.travelqa.tests;

import com.travelqa.core.BaseTest;
import com.travelqa.model.TravelModule;
import com.travelqa.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NavigationTests extends BaseTest {
    @Test
    public void homepageLoads() {
        Assert.assertEquals(new HomePage(driver).title(), "TravelQA Practice Portal");
    }

    @Test(dataProvider = "modules", dataProviderClass = TravelData.class)
    public void moduleNavigation(TravelModule module) {
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.hasModule(module));
        Assert.assertEquals(home.openModule(module).moduleTitle(), module.label());
    }
}
