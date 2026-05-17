package com.demo_webshop_Testcases;

import com.demo_webshop_Pages.Home_page;
import org.openqa.selenium.By;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import utils.Get_Excel_TestData;

import java.io.IOException;

import static utils.Get_Screenshot.get_sc;

@Listeners(Mylistener.class)
public class Login_Test extends Testbase {
    @Test(dataProvider = "Login")
    void Login_Test_001(String name, String pwd,String exp_re){
        Home_page hp = new Home_page(driver);
        hp.click_on_loginlink();
        driver.findElement(By.id("Email")).sendKeys(name);
        driver.findElement(By.id("Password")).sendKeys(pwd);
        driver.findElement(By.xpath("(//*[@type='submit'])[2]")).click();
        try
        {
           String error_msg= driver.findElement(By.xpath("//div[@class='message-error']//span")).getText();
            SoftAssert softassert = new SoftAssert();//creating the object to use the soft assert we have to create the soft assert
            softassert.assertEquals(error_msg,"Login was unsuccessful. Please correct the errors and try again.");
//           Assert.assertEquals(error_msg,"Login was unsuccessful. Please correct the errors and try again485");// Hard assert
//            System.out.println("Test is passed ");
            get_sc(driver,"login");
            softassert.assertAll();
        }
        catch (Exception e )
        {
            System.out.println("Test is failed");
//            Assert.assertTrue(false);
        }
    }
    @DataProvider(name ="Login")
    String[][] login_Data() throws IOException {
        String [][] d= Get_Excel_TestData.excel_get_data("./TestData_excel/testdata.xlsx","login");//,{"xys@gmail.com","123456"}, {"abs@gmail.com","789456"}};
        return d;
    }
}
