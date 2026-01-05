package SeleniumTest.KeyboardActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;
public class MouseClick {
    public static void main(String [] args){
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/?m=1");

       WebElement copyText = driver.findElement(By.xpath("//button[normalize-space()='Copy Text']"));
       new Actions(driver)
               .doubleClick(copyText)
               .perform();

       String value = driver.findElement(By.xpath("//input[@id='field2']")).getText();
       System.out.println(value);

    }
}
