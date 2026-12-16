package popupspackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

public class HandlingChildWindowPopUP
{
    public static void main(String[] args)
    {
      try
      {
          WebDriver driver = new ChromeDriver();

          driver.manage().window().maximize();

          driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

          driver.get("https://www.shoppersstack.com/");

          FluentWait<WebDriver> wait = new FluentWait<>(driver);
          wait.pollingEvery(Duration.ofSeconds(2));
          wait.withTimeout(Duration.ofSeconds(20));
          wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@href='/electronics']")))
                  .click();
          wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//img[@alt='Bassheads 100']")))
                  .click();

          String parentId = driver.getWindowHandle();

          wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[name()='svg' and @data-testid='InfoOutlinedIcon']")))
                  .click();

          java.util.Set<String> allWindowIds  = driver.getWindowHandles();

          for(String windowId : allWindowIds)
          {
              if (!windowId.equals(parentId))
              {
                 driver.switchTo().window(windowId);

                 Thread.sleep(2000);

                 driver.close();
              }
          }


      }
      catch (Exception e)
      {
          e.printStackTrace();
      }
    }
}
