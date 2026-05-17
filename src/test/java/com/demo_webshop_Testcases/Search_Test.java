package com.demo_webshop_Testcases;

import com.demo_webshop_Pages.Home_page;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.time.Duration;

public class Search_Test extends Testbase{
        @Test
        void search_test_001(){
            Home_page hp= new Home_page(driver);
            hp.enter_the_search_item("Redimi");
        }
    }

