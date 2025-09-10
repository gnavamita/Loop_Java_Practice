package RCVDemo;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class RadioButton {
    public static void main(String[] args) {


        WebDriverManager.firefoxdriver().setup();
        WebDriver driver = new FirefoxDriver();

        driver.get("https://www.singaporeair.com/en_UK/in/home/book/bookflight");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("///*[@id=\"hwidget\"]/div[2]/div/div[1]/li[2]/div/div/span")).click();

        WebElement radio = driver.findElement(By.id("eticketNumber"));
        radio.click();
        System.out.println(radio.isSelected());


    }
}
