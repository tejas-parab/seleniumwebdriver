package SeleniumTest.day6;
import org.openqa.selenium.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumTest6 {
    public static void main(String [] args) throws InterruptedException{

        WebDriver driver = new ChromeDriver();

        driver.get("https://testautomationpractice.blogspot.com/");

        Thread.sleep(3000);

        WebElement sun = driver.findElement(By.xpath("//input[@id='sunday']"));
        WebElement mon = driver.findElement(By.xpath("//input[@id='monday']"));
        //before
        System.out.println(sun.isSelected());
        System.out.println(mon.isSelected());

        sun.click();
        //mon.click();

        //after
        System.out.println(sun.isSelected());
        System.out.println(mon.isSelected());


    }
}
