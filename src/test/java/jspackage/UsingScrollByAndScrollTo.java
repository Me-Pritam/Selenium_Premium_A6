package jspackage;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class UsingScrollByAndScrollTo
{
    public static void main(String[] args)
    {
     try
     {
         WebDriver driver = new ChromeDriver();

         driver.manage().window().maximize();

         driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

         driver.get("https://www.worldometers.info/geography/flags-of-the-world/");

         driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

         JavascriptExecutor executor = (JavascriptExecutor) driver;

//         executor.executeScript("window.scrollBy(0,2000)");
//         Thread.sleep(2000);
//         executor.executeScript("window.scrollBy(0,2000)");
//         Thread.sleep(2000);
//         executor.executeScript("window.scrollBy(0,2000)");
//         Thread.sleep(2000);

         executor.executeScript("window.scrollBy({top:2000,behavior:'smooth'})");
         Thread.sleep(2000);
         executor.executeScript("window.scrollBy({top:2000,behavior:'smooth'})");
         Thread.sleep(2000);
         executor.executeScript("window.scrollBy({top:2000,behavior:'smooth'})");
         Thread.sleep(2000);



     }
     catch (Exception e)
     {
         e.printStackTrace();
     }
    }
}
