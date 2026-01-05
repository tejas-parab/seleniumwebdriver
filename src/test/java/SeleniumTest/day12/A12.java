package SeleniumTest.day12;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class A12 {
    public static void main(String []args) throws InterruptedException{

        WebDriver driver = new ChromeDriver();

        driver.get("https://blazedemo.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebElement departlink = driver.findElement(By.xpath("//select[@name='fromPort']"));

        driver.findElement(By.xpath("//select[@name='fromPort']")).click();
        driver.findElement(By.xpath("//select[@name='fromPort']//option[text()='Boston']")).click();

        driver.findElement(By.xpath("//select[@name='toPort']")).click();
        driver.findElement(By.xpath("//select[@name='toPort']//option[text()='New York']")).click();

        driver.findElement(By.xpath("//input[@class='btn btn-primary']")).click();

        //DynamicTable
        int rows = driver.findElements(By.xpath("//table[@class='table']//tbody//tr")).size();


        int cols = driver.findElements(By.xpath("//table[@class='table']//thead//th")).size();

        for(int r=1; r<=rows;r++){
            for(int c=6;c<=cols;c++){
                List <WebElement> priceElements = driver.findElements(By.xpath("//table[@class='table']//tbody//tr["+r+"]//td["+c+"]"));

                List<PriceElement> priceList = new ArrayList<>();

               for(WebElement element:priceElements){
                    String priceText = element.getText().trim();

                    String cleanedPrice = priceText.replace("$","");
                    double priceValue = Double.parseDouble(cleanedPrice);

                    priceList.add(new PriceElement(priceValue,element));
                }
                Collections.sort(priceList,(a,b)->Double.compare(a.price,b.price));

                for(PriceElement list :priceList){
                    System.out.print(list.element.getText());
                }
            if(!priceList.isEmpty()){
                PriceElement cheapest = priceList.get(0);
                System.out.println(cheapest.price);
             }
                  }

        }
//        driver.findElement(By.xpath("//input[@name='inputName']")).sendKeys("victor");
//        driver.findElement(By.xpath("//input[@name='address']")).sendKeys("--");
//        driver.findElement(By.xpath("//input[@name='city']")).sendKeys("--");
//        driver.findElement(By.xpath("//input[@name='state']")).sendKeys("--");
//        driver.findElement(By.xpath("//input[@name='zipCode']")).sendKeys("123345");
//
//        driver.findElement(By.xpath("//input[@name='cardType']")).click();
//        driver.findElement(By.xpath("//input[@name='cardType']//option[text()='Visa']")).click();
//
//        driver.findElement(By.xpath("//input[@name='creditCardNumber']")).sendKeys("123345");
//
//        driver.findElement(By.xpath("//input[@name='creditCardMonth']")).sendKeys("4");
//
//        driver.findElement(By.xpath("//input[@name='creditCardYear']")).sendKeys("123345");
//
//        driver.findElement(By.xpath("//input[@name='@nameOnCard']")).sendKeys("victor");
//
//        driver.findElement(By.xpath("//input[@name='rememberMe']")).click();
//
//        driver.findElement(By.xpath("//input[@type='submit']")).click();
//
//
//
//
//

//        Select departoption = new Select(departlink);
//
//        List<WebElement> departlist= departoption.getOptions();
//
//        for(WebElement list : departlist){
//            if(departlist.equals("Boston")){
//                driver.
//            }
//        }
     driver.quit();
    }
    static class PriceElement{
        double price;
        WebElement element;

        PriceElement(double price,WebElement element){
            this.price = price;
            this.element = element;
        }
    }

}
