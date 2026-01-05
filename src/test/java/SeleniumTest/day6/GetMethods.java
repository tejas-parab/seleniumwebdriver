package SeleniumTest.day6;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class GetMethods {
    public static void main(String [] args){

        WebDriver driver = new ChromeDriver();
        //get(url)-takes url of browser
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        //getTitle()-returns Title of page
        System.out.println(driver.getTitle());

        //getCurrentUrl()-returns URL of Current Page
        System.out.println(driver.getCurrentUrl());

        //getPageSource()-returns Source code of page
        System.out.println(driver.getPageSource());

        //getWindowHandle()- returns WindowID of the page
        String windowid = driver.getWindowHandle();
        System.out.println("Window ID:"+windowid);

        //getWindowHandles()- returns WindowID's of multiple browser windows
        driver.findElement(By.linkText("OrangeHRM, Inc")).click();
        Set<String> windowids = driver.getWindowHandles();
        System.out.println(windowids);





    }
}
