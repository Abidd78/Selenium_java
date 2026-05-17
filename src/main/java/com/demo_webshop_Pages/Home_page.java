package com.demo_webshop_Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class Home_page {
    WebDriver driver;
    public  Home_page(WebDriver driver){
        this.driver = driver; // equalizing the driver with the driver by using the this command
        PageFactory.initElements(driver,this);
    }
    @FindBy(linkText = "Register")
    private WebElement reg_link;

    @FindBy(linkText = "Log in")
    private WebElement login_link;

    @FindBy(id = "small-searchterms")
    private WebElement search_text_box;

    @FindBy(xpath = "//input[@value='Search']")
    private WebElement search_button;

    @FindBy(xpath = "//*[@type='radio']")
    List<WebElement> radio_button;

    @FindBy(id = "vote-poll-1")
    WebElement vote_button;

    public void click_on_reg_link(){
        reg_link.click();
    }
    public void click_on_loginlink(){
        login_link.click();
    }
    public void enter_the_search_item(String item)
    {
        search_text_box.sendKeys(item);
        search_button.click();
    }
    public void vote(String choice)
    {
        for(WebElement i : radio_button)
        {
            if(i.getText().equalsIgnoreCase(choice))
            {
                i.click();
            }
        }
        vote_button.click();

    }
}
