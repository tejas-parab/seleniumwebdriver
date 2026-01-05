package SeleniumTest.day5;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
public class XPathAxes {
public static  void main(String [] args){

    WebDriver driver = new ChromeDriver();

    driver.get("https://money.rediff.com/index.html");

    //parent
    driver.findElement(By.xpath("//input[@name='srchword']/parent::div"));

    //child
    driver.findElement(By.xpath("//form[@name='srchform']/child::div[2]"));

    //following
    driver.findElement(By.xpath("//input[@type='hidden']/following::input"));

    //preceding
    driver.findElement(By.xpath("//input[@type='submit']//preceding::input"));

    //following-sibling
    driver.findElement(By.xpath("//div[@id='div_domestic']/following-sibling::div"));

    //preceding-sibling
    driver.findElement(By.xpath("//div[@id='corporateAnn']/preceding-sibling::div[1]"));

    //chained xpath
    driver.findElement(By.xpath("//div[@id='SearchBoxHeader']/div/div/div/input[2]"));

    driver.quit();
}
}
