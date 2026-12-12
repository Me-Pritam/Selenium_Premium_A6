package popupspackage;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HandlingJSPopUPs
{
    public static void main(String[] args)
    {
      try
      {
          WebDriver driver = new ChromeDriver();

          driver.manage().window().maximize();

          driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

          driver.get("https://vinothqaacademy.com/alert-and-popup/");

          WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));

          Thread.sleep(2000);

          if (wait.until(ExpectedConditions.stalenessOf(wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@name='alertbox']"))))))
          {
              wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@name='alertbox']")))
                      .click();

              Thread.sleep(2000);

              Alert jsAlert = driver.switchTo().alert();

              jsAlert.accept();

              Thread.sleep(2000);

              wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@name='confirmalertbox']")))
                      .click();

              Thread.sleep(2000);

              jsAlert.dismiss();

              Thread.sleep(2000);

              wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@name='promptalertbox1234']")))
                      .click();

              Thread.sleep(2000);

              jsAlert.sendKeys("Yes");

              Thread.sleep(2000);

              jsAlert.accept();
          }


      }
      catch (Exception e)
      {
          e.printStackTrace();
      }
    }
}
