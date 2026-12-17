package jspackage;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class InteractingWithElements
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

          org.openqa.selenium.WebElement flagOfDenmark = driver.findElement(By.xpath("//a[@href='/images/flags/original/dk.webp']"));

          JavascriptExecutor executor = (JavascriptExecutor) driver;

//          executor.executeScript("document.querySelector(\"a[href='/images/flags/original/bb.webp']\").click()");

          executor.executeScript("arguments[0].click();",flagOfDenmark);
      }
      catch (Exception e)
      {
          e.printStackTrace();
      }
    }
}
