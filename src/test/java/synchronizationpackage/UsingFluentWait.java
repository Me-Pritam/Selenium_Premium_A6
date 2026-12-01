package synchronizationpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

import java.time.Duration;
import java.util.List;
import java.util.Set;

public class UsingFluentWait
{
    public static void main(String[] args)
    {
      try
      {
          WebDriver driver = new ChromeDriver();

          driver.manage().window().maximize();

          driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

          driver.get("https://www.irctc.co.in/nget/train-search");

          FluentWait<WebDriver> wait = new FluentWait(driver);

          wait.pollingEvery(Duration.ofSeconds(1));
          wait.withTimeout(Duration.ofSeconds(15));
          wait.ignoring(Exception.class);

          wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='English']")))
                  .click();

          String parentId = driver.getWindowHandle();

          wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='MEALS']")))
                  .click();

          wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@href='http://menurates.irctc.co.in/']")))
                  .click();

          Set<String> allWindowIds = driver.getWindowHandles();

          for(String windowId : allWindowIds)
          {
              if (!windowId.equals(parentId))
              {
                  driver.switchTo().window(windowId);
                  break;
              }
          }

          wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='meal']/child::a[text()='Meal']")))
                  .click();

          wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//iframe[@src='standared_meal.html']")));

          List< WebElement> allItems = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//table[@class='listmenu tablewhites']/descendant::tr/child::td[2]")));

          for(WebElement items : allItems)
          {
              System.out.println(items.getText());
          }


      }
      catch (Exception e)
      {
          e.printStackTrace();
      }
    }
}
