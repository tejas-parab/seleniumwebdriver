package SeleniumTest.day12;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;

import java.lang.reflect.Array;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class StaticTable {
    public static void main(String []args){
    WebDriver driver = new ChromeDriver();

    driver.get("https://testautomationpractice.blogspot.com/?m=1");

    int rows = driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();

    int cols = driver.findElements(By.xpath("//table[@name='BookTable']//tr//th")).size();


//    for(int r=2;r<=rows;r++){
//        for(int c=1;c<=cols;c++){
//            System.out.print(driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText());
//            System.out.print(" ");
//            }
//        }
//
//     List<WebElement> bookNames =  driver.findElements(By.xpath("//table[@name=BookTable]//tr//td"));
//
    for(int r=2;r<=rows;r++){
        for(int c=1;c<=1;c++){
            System.out.println(driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText());
            List<WebElement> bookNames = driver.findElements(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]"));
           // bookNames.sort();
          }
        }

    }
}
