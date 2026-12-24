package com.travelqa.tests;

import com.travelqa.core.BaseTest;
import com.travelqa.pages.AccountPage;
import com.travelqa.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AccountTests extends BaseTest {
    @Test
    public void malformedMobileRejected() {
        AccountPage page = new HomePage(driver).openAccount().mobile("123").validate();
        Assert.assertEquals(page.message(), "Enter a valid 10-digit mobile number");
    }

    @Test
    public void validFormatDoesNotSendOtp() {
        AccountPage page = new HomePage(driver).openAccount().mobile("9999999999").validate();
        Assert.assertEquals(page.message(), "Valid format; no OTP sent");
        page.close();
        Assert.assertFalse(page.open());
    }
}
