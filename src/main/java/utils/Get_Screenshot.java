package utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;

public class Get_Screenshot {
    public static void get_sc(WebDriver driver,String sc_name) throws IOException {//calling the driver from the where this function is calling
        TakesScreenshot sc= (TakesScreenshot)driver;// as it is a interface we cannot create this as a object and chrome is already upcasted
//        so it has to be downcast so for that we are using this.
        File sf= sc.getScreenshotAs(OutputType.FILE);
        File df= new File("./sc_/"+sc_name+".png");
        FileUtils.copyFile(sf,df);
    }
}
