package popupspackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HandlingAlertWithSwitchTo
{
    public static void main(String[] args)
    {
      try
      {
          WebDriver driver = new ChromeDriver();

          driver.manage().window().maximize();

          driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

          driver.get("https://vinothqaacademy.com/alert-and-popup/");

          driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

          WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));

          wait.until(ExpectedConditions.stalenessOf(driver.findElement(By.xpath("//button[@name='alertbox']"))));

          wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@name='alertbox']")))
                  .click();

          wait.until(ExpectedConditions.alertIsPresent()).accept();
      }
      catch (Exception e)
      {
          e.printStackTrace();

      }
    }
}
