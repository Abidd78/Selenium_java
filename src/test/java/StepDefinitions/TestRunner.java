package StepDefinitions;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/Features",
    glue = "StepDefinitions",
    tags = "@smoke",
    plugin= {"pretty",
    "html:D:/Selenium_Project_FW/html_reports/demo.html",
            "json:D:/Selenium_Project_FW/json_reports/demo.json",
            "Summary"
    }// for generating the report
)
public class TestRunner {
}
