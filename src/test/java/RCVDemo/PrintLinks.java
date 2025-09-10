package RCVDemo;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.List;

public class PrintLinks {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.firefoxdriver().setup();
        WebDriver driver = new FirefoxDriver();

        driver.get("https://www.sugarcrm.com/au/");
        driver.findElement(By.xpath("//*[@id=\"CybotCookiebotDialogBodyLevelButtonLevelOptinAllowAll\"]")).click();

        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//*[@id=\"main\"]/div[1]/div[1]/a[2]")).click();

       List<WebElement> allTgas =  driver.findElements(By.tagName("a"));
        System.out.println(allTgas.size());



        for (int i=0; i<allTgas.size(); i++){
            System.out.println("Links on page are : "+ allTgas.get(i).getAttribute("href"));
            System.out.println("Links on page are : "+ allTgas.get(i).getText());
        }



    }
}
