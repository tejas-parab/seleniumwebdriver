package SeleniumTest.KeyboardActions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class KeyboardActions {

    public static void main(String [] args){
        WebDriver driver = new ChromeDriver();
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.selenium.dev/selenium/web/single_text_input.html");

        new Actions(driver)
                .keyDown(Keys.SHIFT)
                .sendKeys("a")
                .perform();
    WebElement textField = driver.findElement(By.id("textInput"));
//
//        if(textField.equals('A')){
//            System.out.println("1");
//        }
        Assertions.assertEquals("A",textField.getAttribute("value"));


    }
}
