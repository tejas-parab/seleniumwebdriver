package SeleniumTest.day7;
import org.openqa.selenium.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

public class FluentWaitDemo {
    public static void main(String []args){
        WebDriver driver = new ChromeDriver();

        //Fluent wait declaration
        Wait<WebDriver> mywait = new FluentWait<WebDriver>(driver);

    }
}
