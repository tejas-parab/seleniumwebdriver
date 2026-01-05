package SeleniumTest.day11;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class SelectDropdown {
    public static void main(String[] args){
        WebDriver driver = new ChromeDriver();

        driver.get("https://testautomationpractice.blogspot.com/?m=1");

        WebElement selectid = driver.findElement(By.xpath("//select[@class='form-control']"));

        Select dropdown = new Select(selectid);

        List<WebElement> options = dropdown.getOptions();

//        for(int i=0 ;i<options.size();i++){
//            String opt = options.get(i).getText();
//            System.out.println(opt);
//        }
        //System.out.println(options.size());

        for(WebElement option:options){
            String opt = option.getText();
            System.out.println(opt);
        }








    }
}
