package SeleniumTest.day1;

import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumTest {
    public static  void main(String [] args){
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://www.opencart.com/index.php?route=cms/demo");

        String act_title = driver.getTitle();

        if(act_title.equals("OpenCart - Demo"))
        {
            System.out.println("Test passed");
        }
        else {
            System.out.println("Test Failed");
        }

        driver.close();
    }
}
