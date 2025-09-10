package RCVDemo;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.List;
import java.util.Set;

public class Basic_Methods {

    public static String browser = "firefox";
    public static WebDriver driver;

    public static void main(String[] args) throws InterruptedException {

        if (browser.equals("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        } else if (browser.equals("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        } else if (browser.equals(("edge"))) {
            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
        }

        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();

//        String currentUrl = driver.getCurrentUrl();
//        System.out.println(currentUrl);
//
//        String getTitle = driver.getTitle();
//        System.out.println(getTitle);
//
//        String getPageSource = driver.getPageSource();
//        System.out.println(getPageSource);

        //  driver.navigate().to("http://google.com");

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");

        driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
        List<WebElement> webelements = driver.findElements(By.xpath("//*[@class=\"inventory_list\"]/div"));
        System.out.println(webelements);
        driver.navigate().to("https://www.sugarcrm.com/au/");
        driver.findElement(By.xpath("//*[@id=\"CybotCookiebotDialogBodyLevelButtonLevelOptinAllowAll\"]")).click();
        Thread.sleep(2000);

        String windowHandle = driver.getWindowHandle();
        System.out.println(windowHandle);

        driver.findElement(By.xpath("//*[@id=\"main\"]/div[1]/div[1]/a[2]")).click();
        Set<String> windowHanldes = driver.getWindowHandles();
        System.out.println(windowHanldes);

        driver.close();
    }
}
