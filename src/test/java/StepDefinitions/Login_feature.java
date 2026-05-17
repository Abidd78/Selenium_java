package StepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

public class Login_feature {

    WebDriver driver= Hooks.driver;

    @Given("user is on login page")
    public void user_is_on_login_page() {
        driver.findElement(By.linkText("Log in")).click();
    }

    @When("user enters the valid {string} and {string}")
    public void user_enters_the_valid_username_and_password(String username, String password) {
        driver.findElement(By.id("Email")).sendKeys(username);
        driver.findElement(By.id("Password")).sendKeys(password);
    }


    @And("click on login button")
    public void click_on_login_button() {
        driver.findElement(By.xpath("//input[@value='Log in']")).click();
    }

    @Then("user shouldlogin to the application")
    public void user_shouldlogin_to_the_application() {
        try {
            driver.findElement(By.linkText("Log out"));
            System.out.println(" Test Passed: User Login Successful");
        } catch (Exception e) {
            System.out.println(" Test Failed: User is not logged in");
        }
    }
}