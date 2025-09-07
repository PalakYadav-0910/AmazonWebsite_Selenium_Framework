package com.amazon.basetest;

import com.amazon.base.BasePage;
import com.amazon.pages.BusinessPage;
import com.amazon.pages.HomePage;
import com.amazon.pages.RegistrationPage;
import com.amazon.pages.SignInPage;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    public WebDriver driver;
    public BasePage basePage;
    public RegistrationPage registrationPage;
    public SignInPage signInPage;
    public HomePage homePage;
    public BusinessPage businessPage;

    @BeforeMethod
    public void baseSetUp(){
        basePage = new BasePage();
        driver = basePage.getBrowserDriver("chrome");
        driver.get("");
        registrationPage = new RegistrationPage();
        signInPage = new SignInPage();
    }

    @AfterMethod
    public void closeBrowser(){
        basePage.quitDriver();
    }
}