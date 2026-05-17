package com.demo_webshop_Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class Reg_page {
    WebDriver driver;
    public  Reg_page(WebDriver driver) {
        this.driver = driver; // equalizing the driver with the driver by using the this command
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//input[@type='radio']")
    private List<WebElement> radio_button;

    @FindBy(id = "FirstName")
    private WebElement f_n;

    @FindBy(id = "LastName")
    private WebElement l_n;

    @FindBy(id = "Email")
    private WebElement email;

    @FindBy(id = "Password")
    private WebElement pwd;

    @FindBy(id = "ConfirmPassword")
    private WebElement cpwd;

    @FindBy(id = "register-button")
    private WebElement reg_button;

    public void user_login(String g, String f_name, String l_name,String uemail, String pswrd, String cpswrd){
        for(WebElement i:radio_button)
        {
            if(i.getText().equalsIgnoreCase(g))
                i.click();
        }
        f_n.sendKeys(f_name);
        l_n.sendKeys(l_name);
        email.sendKeys(uemail);
        pwd.sendKeys(pswrd);
        cpwd.sendKeys(cpswrd);
        reg_button.click();

    }

}
