package RCVDemo;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.io.File;
import java.io.IOException;
import java.util.Date;

public class ScreenshotDemo {


    public static void main(String[] args) throws IOException {

        Date currentdate = new Date();
        System.out.println(currentdate);
        String screenshotfilename = currentdate.toString().replace(" ", "-").replace(":", "-");
        System.out.println(screenshotfilename);

        WebDriverManager.firefoxdriver().setup();
        WebDriver driver = new FirefoxDriver();


        driver.get("https://www.ebay.com/");
        driver.manage().window().maximize();

       File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(screenshot, new File(".//screenshot//" +screenshotfilename +".png"));

//"httP://" +USERNAME +":"+ PASSWORD + "@THE_LINK/BASIC_AUTH");

       //" https://admin:admin@the internet_link");
    }
}
