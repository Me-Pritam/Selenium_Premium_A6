package actionspackage;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class UsingKeyBoardActions
{
    public static void main(String[] args)
    {
      try
      {
          WebDriver driver = new ChromeDriver();

          driver.manage().window().maximize();

          driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

//          driver.get("https://practice.expandtesting.com/key-presses?");

          driver.get("https://vinothqaacademy.com/demo-site-keyboard-events/");

          driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

          Actions action = new Actions(driver);

//          action.sendKeys(driver.findElement(By.xpath("//input[@id='target']")), Keys.ENTER)
//                  .pause(Duration.ofSeconds(1))
//                  .sendKeys(Keys.CONTROL)
//                  .pause(Duration.ofSeconds(1))
//                  .sendKeys("P")
//                  .perform();

          WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));

//          action.click(wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.xpath("//input[@id='vts-search']")))))
//                  .pause(Duration.ofSeconds(2))
//                  .keyDown(Keys.CONTROL)
//                  .sendKeys("javascript")
//                  .keyUp(Keys.CONTROL)
//                  .perform();

                if(wait.until(ExpectedConditions.stalenessOf(driver.findElement(By.xpath("//input[@id='vts-search']")))))
                {
                    action.click(driver.findElement(By.xpath("//input[@id='vts-search']")))
                            .pause(Duration.ofSeconds(2))
                            .keyDown(Keys.SHIFT)
                            .sendKeys("javascript")
                            .keyUp(Keys.SHIFT)
                            .pause(Duration.ofSeconds(2))
                            .keyDown(Keys.ARROW_DOWN)
                            .keyUp(Keys.ARROW_DOWN)
                            .sendKeys(Keys.ENTER)
                            .perform();
                }

      }

      catch (Exception e)
      {

          e.printStackTrace();
      }
    }
}
