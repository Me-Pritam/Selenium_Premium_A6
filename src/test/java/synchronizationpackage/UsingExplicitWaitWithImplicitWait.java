package synchronizationpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class UsingExplicitWaitWithImplicitWait
{
    public static void main(String[] args)
    {
      try
      {
          WebDriver driver = new ChromeDriver();

          driver.manage().window().maximize();

          driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

          driver.get("https://demoapps.qspiders.com/ui/progress/element?sublist=2");

          driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

          WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));

          wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.xpath(
                  "//input[@placeholder='Enter time in seconds']"))))
                  .sendKeys("1");

          wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath(
                  "//button[text()='Start']"))))
                  .click();

          wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath(
                  "//select[starts-with(@class,'border-0 px-3 py-3')]"))))
                  .click();

      }
      catch (Exception e)
      {
          e.printStackTrace();
      }
    }
}
