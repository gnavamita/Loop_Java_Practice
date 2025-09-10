package RCVDemo;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class IframeDemo {
    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.firefoxdriver().setup();
        WebDriver driver = new FirefoxDriver();

        driver.get("https://www.w3schools.com/jsref/tryit.asp?filename=tryjsref_alert");
        driver.manage().window().maximize();

        driver.switchTo().frame(0);
        driver.findElement(By.xpath("/html/body/button")).click();
        String alerttext = driver.switchTo().alert().getText();
        System.out.println(alerttext);
        Thread.sleep(2000);
        driver.switchTo().alert().accept();



        driver.switchTo().parentFrame();
        System.out.println(driver.getTitle());


    }

}
