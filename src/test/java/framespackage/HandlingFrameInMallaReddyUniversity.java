package framespackage;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HandlingFrameInMallaReddyUniversity
{
    public static void main(String[] args)
    {
      try
      {
          WebDriver driver = new ChromeDriver();

          driver.manage().window().maximize();

          driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

          driver.get("https://www.mallareddyuniversity.ac.in/");

          driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

          driver.findElement(By.xpath("//span[text()='CAMPUS']"))
                  .click();

          FluentWait<WebDriver> wait = new FluentWait(driver);

          wait.pollingEvery(Duration.ofSeconds(2));
          wait.withTimeout(Duration.ofSeconds(20));
          wait.ignoring(Exception.class);

          wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(driver.findElement(By.xpath("//iframe[starts-with(@title,'Malla Reddy University, Hyderabad - 2025')]"))))
          ;


          wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@aria-label='Play video']")))
                  .click();
      }
      catch (Exception e)
      {
          e.printStackTrace();
      }
    }
}
