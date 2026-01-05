package SeleniumTest2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumTest2 {
    public static void main(String [] args){
        WebDriver driver = new ChromeDriver();
        driver.get("https://demo.nopcommerce.com/");

        //tag id
        WebElement input = driver.findElement(By.cssSelector("input#small-searchterms"));
        input.sendKeys("iphone");

        WebElement search = driver.findElement(By.cssSelector("button.button-1 "));
        search.click();
    }
}
