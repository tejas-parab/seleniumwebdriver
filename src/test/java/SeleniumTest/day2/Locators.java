package SeleniumTest.day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Locators {
    static void main(String[] args){
        WebDriver driver = new ChromeDriver();
        driver.get("https://demo.opencart.com/");

//        //name
//        driver.findElement(By.name("search")).sendKeys("tom");
//
//        //id
//        boolean Display = driver.findElement(By.id("logo")).isDisplayed();
//        System.out.println(Display);
//
//        //linkText & partialLinkText
//        driver.findElement(By.linkText("Laptops & Notebooks"));
//        driver.findElement(By.partialLinkText("Laptops & N"));

        //className
        List<WebElement> headerLinks = driver.findElements(By.className("list-inline-item"));
        System.out.println("Number of header Links:"+headerLinks.size());

        //tagName
       List<WebElement> links =  driver.findElements(By.tagName("a"));
       System.out.println("Total number of lins"+links);


       List<WebElement> images = driver.findElements(By.tagName("img"));
       System.out.println("total number of images:"+images.size());
        driver.quit();
    }
}
