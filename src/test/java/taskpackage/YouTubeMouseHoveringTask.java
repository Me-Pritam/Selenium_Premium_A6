package taskpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class YouTubeMouseHoveringTask
{
    public static void main(String[] args)
    {
      try
      {
          WebDriver driver = new ChromeDriver();

          driver.manage().window().maximize();

          driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));

          driver.get("https://www.youtube.com/");

          driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));

          Actions action = new Actions(driver);

          action.pause(Duration.ofSeconds(2))
                  .sendKeys(driver.findElement(By.xpath("//input[@name='search_query']")),"Jim Jim tara")
                  .pause(Duration.ofSeconds(2))
                  .click(driver.findElement(By.xpath("//button[@title='Search']")))
                  .perform();

          action.pause(Duration.ofSeconds(2))
                  .click(driver.findElement(By.xpath("//a[starts-with(@aria-label,'Jim Jim Tara - Official Song')]")))
                  .perform();

          action.pause(Duration.ofSeconds(2))
                  .moveToElement(driver.findElement(By.xpath("//div[@class='html5-video-container']/video")))
                  .pause(Duration.ofSeconds(2))
                  .moveToElement(driver.findElement(By.xpath("//button[@aria-label='Full screen keyboard shortcut f']")))
//                  .pause(Duration.ofSeconds(2))
                  .click()
//                  .doubleClick()
                  .perform();


      }
      catch (Exception e)
      {
          e.printStackTrace();
      }
    }
}
