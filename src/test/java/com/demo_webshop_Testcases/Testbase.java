package com.demo_webshop_Testcases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.*;

import java.time.Duration;

public class Testbase {
    WebDriver driver;
    String browser;
    @BeforeMethod
    void set_up()
    {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
        driver.get("https://demowebshop.tricentis.com/");
    }
//    @Parameters("browser")
//    @BeforeMethod
//    void setup(String browser) {
//        this.browser=browser;
//        msg();
//        if (browser.equalsIgnoreCase("Chrome"))
//            driver = new ChromeDriver();
//        else if (browser.equalsIgnoreCase("Firefox"))
//            driver = new FirefoxDriver();
//        else if (browser.equalsIgnoreCase("Safari"))
//            driver = new SafariDriver();
//        else if (browser.equalsIgnoreCase("Edge"))
//            driver = new EdgeDriver();
//        driver.manage().window().maximize();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
//        driver.get("https://demowebshop.tricentis.com/");
//    }
    @AfterMethod
    void done() {
//        msg();
        driver.quit();
    }


    @BeforeClass
    void msg(){ System.out.println("Test started with "+ browser);}

    @AfterClass
    void msg1(){ System.out.println("Test Ended with "+ browser);}
}