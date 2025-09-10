package RCVDemo;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class MultiSelect {
    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.firefoxdriver().setup();
        WebDriver driver = new FirefoxDriver();

        driver.get("https://www.sugarcrm.com/au/");
        driver.findElement(By.xpath("//*[@id=\"CybotCookiebotDialogBodyLevelButtonLevelOptinAllowAll\"]")).click();

        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//*[@id=\"main\"]/div[1]/div[1]/a[2]")).click();
        WebElement ddown = driver.findElement(By.name("input_8"));
        Select select = new Select(ddown);


//        select.selectByValue("california");
//        select.selectByIndex(5);
//        List<WebElement> allitems = select.getAllSelectedItems()
//        System.out.println(allitems.size);
//        select.deselectAll();
//        select.selectByIndex(5);
//select.selectByValue("value");
//        List<WebElement> allitems = select.getAllSelectedItems();
//
    }
}
