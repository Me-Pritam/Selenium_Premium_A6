package actionspackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class UsingMoveByOffSetSpotify
{
    public static void main(String[] args)
    {
      try
      {
          WebDriver driver = new ChromeDriver();

          driver.manage().window().maximize();

          driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

          driver.get("https://open.spotify.com/");

          driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

          WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));

          Actions action = new Actions(driver);

          WebElement jobsLink = driver.findElement(By.xpath("//a[text()='Jobs']"));

          action.pause(Duration.ofSeconds(2))
                  .click(wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@aria-label='Privacy']/descendant::button"))))
                  .pause(Duration.ofSeconds(2))
                  .moveToElement(driver.findElement(By.xpath("//a[text()='Trending songs']")))
                  .pause(Duration.ofSeconds(2))
                  .scrollByAmount(jobsLink.getLocation().getX()+(jobsLink.getSize().getWidth()/2),jobsLink.getLocation().getY()+(jobsLink.getSize().getHeight()/2))
                  .moveToElement(jobsLink)
                  .click()
                  .perform();
      }
      catch (Exception e)
      {
          e.printStackTrace();
      }
    }
}
