package SeleniumTest.day9;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class HandleCheckboxes {
    public static void main (String [] args) throws InterruptedException{

        WebDriver driver = new ChromeDriver();

        driver.get("https://testautomationpractice.blogspot.com/");

        //specific checkbox
       // driver.findElement(By.xpath("//input[@id='sunday']"));

        //selecting all checkboxes
        //  driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));

        //
       List<WebElement> check = driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
       for(int i=0;i<4;i++){
         check.get(i).click();
       }
        Thread.sleep(3000);
       for(int i=0; i<check.size();i++){
           if(check.get(i).isSelected()){
               check.get(i).click();
           }
       }
        Thread.sleep(3000);


driver.quit();



    }
}
