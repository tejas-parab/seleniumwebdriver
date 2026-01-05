package SeleniumTest.day10;
import org.openqa.selenium.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;


public class Frames {
    public static void main(String []args)
    throws InterruptedException{
        WebDriver driver = new ChromeDriver();
        driver.get("https://ui.vision/demo/webtest/frames/");

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        WebElement frameid = driver.findElement(By.xpath("//frame[@src='frame_3.html']"));

        driver.switchTo().frame(frameid);

        driver.switchTo().frame(0);

        driver.findElement(By.xpath("//div[@id='i24']//div[@class='uHMk6b fsHoPb']")).click();

        driver.switchTo().defaultContent();

        WebElement frame5 = driver.findElement(By.xpath("//frame[@src='frame_5.html']"));

        driver.switchTo().frame(frame5);

        driver.findElement(By.linkText("https://a9t9.com")).click();

        WebElement label = driver.findElement(By.xpath("//a[@id='logo']/img"));
        boolean status = label.isDisplayed();
        System.out.println(status);

        driver.switchTo().defaultContent();

        driver.quit();

    }
}
