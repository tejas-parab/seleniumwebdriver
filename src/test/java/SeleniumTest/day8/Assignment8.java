package SeleniumTest.day8;
import org.openqa.selenium.*;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Set;

public class Assignment8 {
    public static void main(String [] args){
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.findElement(By.xpath("//input[@id='Wikipedia1_wikipedia-search-input']")).sendKeys("Selenium");

        driver.findElement(By.xpath("//input[@type='submit']")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement parentDiv = driver.findElement(By.xpath("//div[@id='Wikipedia1_wikipedia-search-results']"));

        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                By.xpath("//div[@id='Wikipedia1_wikipedia-search-results']//div"), 0));

        List<WebElement> links = parentDiv.findElements(By.tagName("div"));
        //System.out.println("Number of result items: " + links.size());  // Should print 5-10


        List<WebElement> resultLinks = driver.findElements(By.xpath("//div[@id='Wikipedia1_wikipedia-search-results']//a[contains(@href, 'wikipedia.org')]"));
        //System.out.println("Number of Wikipedia links: " + resultLinks.size());

        for(WebElement linksHeader:resultLinks){
            linksHeader.click();
        }


        Set<String> windowID = driver.getWindowHandles();
        for(String winid:windowID){
            String title = driver.switchTo().window(winid).getTitle();
            if(title.equals("Automation Testing Practice")){
                  driver.close();
            }
            System.out.println(title);


        }

    }
}
