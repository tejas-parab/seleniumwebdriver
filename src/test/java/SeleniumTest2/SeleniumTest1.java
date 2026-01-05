package SeleniumTest2;
import org.openqa.selenium.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;

public class SeleniumTest1 {
  public static void main(String [] args){
      WebDriver driver = new ChromeDriver();
      driver.get("https://www.browserstack.com/");
//       try{
//           WebElement element = driver.findElement(By.linkText("Get started free"));
//           element.click();
//       }catch(InvalidSelectorException e){
//           System.out.println("Element not found:"+e.getMessage());
//       }

//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("button.bstack-mm-search-menu ")));
//       try {
//           //WebElement element = driver.findElement(By.cssSelector("button.bstack-mm-search-menu doc-search-menu dropdown-toggle doc-search-cta doc-search-menu-icon doc-menu-toggle hide-md hide-lg hide-xl"));
//           element.click();
//       }catch(TimeoutException e){
//           System.out.println("Element:"+e.getMessage());
//       }

    try {
        WebElement element = driver.findElement(By.xpath("//button[@class='bstack-mm-search-menu doc-search-menu dropdown-toggle doc-search-cta doc-search-menu-icon doc-menu-toggle hide-md hide-lg hide-xl']"));
        element.click();
    }
    catch(ElementNotInteractableException e){
        System.out.println("element not found"+e.getMessage());
    }

      driver.quit();
  }
}
