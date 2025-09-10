package RCVDemo;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class AutoSuggestDropdwn {
    public static void main(String[] args) {


        WebDriverManager.firefoxdriver().setup();
        WebDriver driver = new FirefoxDriver();

        driver.get("https://www.makemytrip.com/");
        driver.findElement(By.xpath("/html/body/div/div/div[1]/div[1]/div[2]/div[2]/div/section/span")).click();

        driver.manage().window().maximize();
        driver.findElement(By.xpath("//span[text()='From']")).click();
        driver.findElement(By.xpath("//input[@placeholder='From']")).sendKeys("Sydney");
        driver.findElement(By.xpath("//input[@placeholder='From']")).sendKeys(Keys.ARROW_DOWN);
        driver.findElement(By.xpath("//input[@placeholder='From']")).sendKeys(Keys.ENTER);


    }
}
