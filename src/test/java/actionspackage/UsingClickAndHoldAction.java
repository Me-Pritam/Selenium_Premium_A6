package actionspackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class UsingClickAndHoldAction
{
    public static void main(String[] args)
    {
      try
      {
          WebDriver driver = new EdgeDriver();

          driver.manage().window().maximize();

          driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

//          driver.get("https://yonobusiness.sbi.bank.in/");

          driver.get("https://demoapps.qspiders.com/ui/clickHold?sublist=0");

          driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

          Actions action = new Actions(driver);

          action.pause(Duration.ofSeconds(2))
                  .clickAndHold(driver.findElement(By.xpath("//div[@id='circle']")))
                  .pause(Duration.ofSeconds(2))
                  .release()
                  .perform();


//          WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
//
//          Actions action = new Actions(driver);
//
//          action.pause(Duration.ofSeconds(2))
//                  .click(wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='Login']"))))
//                          .perform();
//
//          action.pause(Duration.ofSeconds(2)).click(wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//ul[@class='loginemnu']/child::li[@id='loginOfmenu']")))).perform();
//
//         if(wait.until(ExpectedConditions.stalenessOf(driver.findElement(By.xpath("//input[@id='password']")))))
//         {
//             action.sendKeys(driver.findElement(By.xpath("//input[@id='password']")),"Password@12345")
//                     .pause(Duration.ofSeconds(2))
//                     .clickAndHold(wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//img[@src='assets/img/Revamp/icon_eye_close.svg']"))))
//                     .perform();
//         }

      }
      catch (Exception e)
      {
          e.printStackTrace();
      }
    }
}
