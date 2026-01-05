package SeleniumTest.KeyboardActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class MouseEvent {
    public static void main(String [] args){
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/?m=1");

        WebElement mover = driver.findElement(By.xpath("//span[contains(@class,'ui-slider-handle')][1]"));

        //WebElement target = driver.findElement(By.xpath("//div[contains(@class,'ui-slider-range')][@style='left:15%']")).t;
        new Actions(driver)
                .dragAndDropBy(mover,100,0)
                .perform();

        String Value = mover.getAttribute("style");
           System.out.println(Value);

       // assertTrue(Value.contains("left:15%"));

        driver.quit();
    }
}
