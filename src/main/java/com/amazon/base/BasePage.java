package com.amazon.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BasePage {

    protected WebDriver driver;

    //Constructor

    public WebDriver getBrowserDriver(String browserName){
        if(browserName.equalsIgnoreCase("chrome")){
            driver = new ChromeDriver();
        } else if (browserName.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        }else{
            driver = new EdgeDriver();
        }
        return driver;
    }

    public void quitDriver(){
        driver.quit();
    }

    //Common Methods

    //Verify Logo
    public boolean verifyLogo(){
        return false;
    }

    //Verify Tile
    public String verifyTitle(){
        return driver.getTitle();
    }

    //Verify CurrentURL
    public String verifyCurrentUrl(){
        return driver.getCurrentUrl();
    }
}
