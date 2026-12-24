package com.travelqa.tests;

import com.travelqa.model.TravelModule;
import com.travelqa.pages.HomePage;
import com.travelqa.pages.ResultsPage;
import com.travelqa.pages.SearchPage;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.Arrays;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.DataProvider;

public final class TravelData {
    private TravelData() {}

    @DataProvider(name = "modules")
    public static Object[][] modules() {
        return Arrays.stream(TravelModule.values()).map(m -> new Object[]{m}).toArray(Object[][]::new);
    }

    @DataProvider(name = "bookingModules")
    public static Object[][] bookingModules() {
        return Arrays.stream(new TravelModule[]{TravelModule.FLIGHTS, TravelModule.HOTELS,
            TravelModule.VILLAS, TravelModule.TRAINS, TravelModule.BUSES, TravelModule.CABS,
            TravelModule.HOLIDAYS, TravelModule.ACTIVITIES}).map(m -> new Object[]{m}).toArray(Object[][]::new);
    }

    public static String date(int days) {
        return LocalDate.now(ZoneOffset.UTC).plusDays(days).toString();
    }

    public static SearchPage populated(WebDriver driver, TravelModule module, String destination) {
        SearchPage page = new HomePage(driver).openModule(module);
        if (module.route()) page.from("Delhi");
        page.destination(destination).depart(date(10)).travellers("2");
        if (module.returnDate() && module != TravelModule.FLIGHTS) page.returnOn(date(14));
        return page;
    }

    public static ResultsPage results(WebDriver driver, TravelModule module) {
        return populated(driver, module, "Mumbai").search();
    }
}
