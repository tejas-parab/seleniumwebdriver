package SeleniumTest.day12;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;

import java.lang.reflect.Array;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
public class AutoSuggestDropdown {
    public static void main(String []args)throws InterruptedException{

        WebDriver driver = new ChromeDriver();

        driver.get("http://www.google.com");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.findElement(By.name("q")).sendKeys("Selenium");
        Thread.sleep(3000);

        List<WebElement> list = driver.findElements(By.xpath("//ul[@role='listbox']//li//div[@role='option']"));

        System.out.println(list.size());

        for(int i=0;i<list.size();i++){
            System.out.println(list.get(i).getText());
            if(list.get(i).getText().equals("selenium")){
                list.get(i).click();
                break;
            }
        }
       // driver.quit();

    }
}
