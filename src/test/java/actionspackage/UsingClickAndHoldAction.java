package actionspackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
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
          WebDriver driver = new ChromeDriver();

          driver.manage().window().maximize();

          driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

          driver.get("https://yonobusiness.sbi.bank.in/");

          WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));

          Actions action = new Actions(driver);

          action.pause(Duration.ofSeconds(2))
                  .click(wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='Login']"))))
                          .perform();

          action.click(wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//ul[@class='loginemnu']/child::li[@id='loginOfmenu']")))).perform();

         if( wait.until(ExpectedConditions.stalenessOf(wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='password']"))))))
         {
             WebElement passwordField= wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='password']")));

             action.sendKeys(passwordField,"Password@1234")
                     .pause(Duration.ofSeconds(2))
                     .clickAndHold(wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//img[@src='assets/img/Revamp/icon_eye_close.svg']"))))
                     .perform();
         }

         else{
             System.out.println("The Password eye icon is not clickable");
         }
      }
      catch (Exception e)
      {
          e.printStackTrace();
      }
    }
}
