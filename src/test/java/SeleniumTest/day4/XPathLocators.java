package SeleniumTest.day4;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
public class XPathLocators {
public static void main(String [] args){

    WebDriver driver = new ChromeDriver();

    driver.get("https://demo.opencart.com/");
    //xpath with single attribute
   // driver.findElement(By.xpath("//input[@id='small-searchterms']")).sendKeys("samsung");

    //xpath with multiple attributes
    driver.findElement(By.xpath("//select[@id='customerCurrency'] [@aria-label='Currency selector']")).click();

    //xpath with and or operators
    driver.findElement(By.xpath("//img[@alt='Picture for category Electronics' and @title='Show products in category']")).click();
    driver.findElement(By.xpath("//img[@alt='Picture for category Electronics' and @title='Show products in category Electronics']")).click();

    //xpath text()
    driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();

    boolean displayed = driver.findElement(By.xpath("//h2[text()='Featured products']")).isDisplayed();
    System.out.println(displayed);

    String display= driver.findElement(By.xpath("//h2[text()='Featured products']")).getText();
    System.out.println(display);

    //xpath contains()
    driver.findElement(By.xpath("//input[contains(@placeholder,'Sea')]"));

    //xpath starts-with()
    driver.findElement(By.xpath("//input[starts-with(@placeholder,'Sea')]"));

    //chained xpath
    boolean display1 =driver.findElement(By.xpath("//div[@id='logo']/a/img")).isDisplayed();
    System.out.println(display1);

    driver.quit();
    }
}
