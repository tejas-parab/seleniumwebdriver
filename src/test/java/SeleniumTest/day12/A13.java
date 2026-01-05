package SeleniumTest.day12;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class A13 {
    public static void main(String []args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.get("https://blazedemo.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebElement departlink = driver.findElement(By.xpath("//select[@name='fromPort']"));

        driver.findElement(By.xpath("//select[@name='fromPort']")).click();
        driver.findElement(By.xpath("//select[@name='fromPort']//option[text()='Boston']")).click();

        driver.findElement(By.xpath("//select[@name='toPort']")).click();
        driver.findElement(By.xpath("//select[@name='toPort']//option[text()='New York']")).click();

        driver.findElement(By.xpath("//input[@class='btn btn-primary']")).click();

List<WebElement> priceElements = driver.findElements(By.xpath("//table[@class='table']//tbody//tr//td[6]"));
List<PriceElement> priceList = new ArrayList<>();

    }
static class PriceElement{
        WebElement element;
        double price;

        PriceElement(double price,WebElement element){
            this.element = element;
            this.price = price;
        }
}
}


