package SeleniumTest.day11;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;

import java.lang.reflect.Array;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class BootstrapDropdown {
    public static void main(String [] args){
        WebDriver driver = new ChromeDriver();

        driver.get("https://codepen.io/bruce0205/pen/dvZJeJ");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.findElement(By.xpath("//button[@class='multiselect dropdown-toggle btn btn-default']")).click();

        List<WebElement> options = driver.findElements(By.xpath("//ul[contains(@class,'multiselect')]//label"));

        for(WebElement option:options){
            System.out.println(""+option.getText());
        }

        for(WebElement opt:options){
            String option = opt.getText();
            if(option.equals("PHP")||option.equals("Java")||option.equals("SQL")){
                opt.click();
            }
        }





    }
}
