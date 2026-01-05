package SeleniumTest.day3;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;


public class CSSLocators {
    static void main(String[] args){
   WebDriver driver = new ChromeDriver();
    driver.get("https://demo.nopcommerce.com/");

        //tag#id
        //driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("iphone");
        // driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("iphone");

        //tag.className
        //driver.findElement(By.cssSelector("nav.menu-container ")).click();
        //driver.findElement(By.cssSelector(".menu-container ")).click();


        //tag[attribute='value']
        driver.findElement(By.cssSelector("input[placeholder-'Search store']")).click();
        //driver.findElement(By.cssSelector("[placeholder-'Search store']")).click();

         //tag.classname[attribute='value']
        driver.findElement(By.cssSelector("a.menu__link[aria-haspopup='menu']")).click();


    driver.quit();
    }
}
