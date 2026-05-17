package com.demo_webshop_Testcases;

import com.demo_webshop_Pages.Home_page;
import com.demo_webshop_Pages.Reg_page;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.time.Duration;

public class Reg_Page_testcase extends Testbase {
     @Test
     void register_test_001() {
        Home_page hp= new Home_page(driver);
        hp.click_on_reg_link();
        Reg_page rg = new Reg_page(driver);
        rg.user_login("male","Mohammad","Abid","abc@gmail.com","123456","123456");
    }
}