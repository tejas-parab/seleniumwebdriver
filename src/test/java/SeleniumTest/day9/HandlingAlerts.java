package SeleniumTest.day9;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.*;

public class HandlingAlerts {
    public static void main(String [] args)throws InterruptedException{
        WebDriver driver = new ChromeDriver();

        driver.get("https://the-internet.herokuapp.com/javascript_alerts");

        //driver.findElement(By.xpath("//*[@id='content']/div/ul/li[1]/button")).click();

       // driver.switchTo().alert().accept();

        driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click();
        Alert alert = driver.switchTo().alert();
        Thread.sleep(3000);
        alert.sendKeys("elements");

        alert.accept();

    }
}
