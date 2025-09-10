package RCVDemo;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class CheckboxDemo {
    public static void main(String[] args) throws InterruptedException {


        WebDriverManager.firefoxdriver().setup();
        WebDriver driver = new FirefoxDriver();

        driver.get("https://www.sugarcrm.com/au/");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//*[@id=\"CybotCookiebotDialogBodyLevelButtonLevelOptinAllowAll\"]")).click();


        Thread.sleep(2000);
        driver.findElement(By.xpath("//*[@id=\"main\"]/div[1]/div[1]/a[2]")).click();

       WebElement radio = driver.findElement(By.id("/html/body/div[1]/main/div[2]/div/div/div/div/div[1]/h2"));
        Actions actions = new Actions(driver);
        actions.moveToElement(radio);
        actions.perform();



        driver.findElement(By.name("I would like to receive information, tips, and offers on solutions for businesses, as well as other SugarCRM products and services. ")).click();

    }

}
