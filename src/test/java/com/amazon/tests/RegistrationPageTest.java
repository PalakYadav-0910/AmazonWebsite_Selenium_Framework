package com.amazon.tests;

import com.amazon.basetest.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RegistrationPageTest extends BaseTest {
    @BeforeMethod
    public void setUpPage(){
        //Open the Registration Page from Home Page of Amazon
        homePage.openRegistrationPage();
    }

    @Test
    public void isLogoPresent(){
        Assert.assertTrue(registrationPage.verifyLogo(), "ERROR - Logo is not present on the page");
    }

    @Test
    public void pageTitleTest(){
        Assert.assertEquals(registrationPage.verifyTitle(),"Amazon Registration", "ERROR - Page Ttile does not match. Expected: Amazon Registration | Actual: " + registrationPage.verifyTitle());
    }

    @Test
    public void verifyMobileNUmber(){
        registrationPage.verifyMobileNumberFunctionality();
    }

    @Test
    public void signInLinkTest(){
        registrationPage.clickOnSignInLink();
        Assert.assertEquals(signInPage.verifyTitle(), "Amazon Sign In", "ERROR - Sign In Page not opened after clicking on Sign In Link. Expected: Amazon Sign In | Actual: " + signInPage.verifyTitle());
    }

    @Test
    public void createBusinessAccounTest(){
        registrationPage.clickOnCreateBusinessAccountLink();
        Assert.assertEquals(businessPage.verifyTitle(), "Amazon Business", "ERROR - Amazon Business Page not opened after clicking on Create Business Account Link. Expected: Amazon Business | Actual: " + businessPage.verifyTitle());
    }
}
