package taskpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class QtalkToastPopUp
{
    public static void main(String[] args)
    {
      try
      {
          WebDriver driver = new ChromeDriver();

          driver.manage().window().maximize();

          driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

          driver.get("https://chat.qspiders.com/");

          driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

          WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));

          driver.findElement(By.xpath("//input[@id='username']"))
                  .sendKeys("dummyMail@gmail.com");

          driver.findElement(By.xpath("//input[@name='password']"))
                  .sendKeys("Password@1234");

          driver.findElement(By.xpath("//button[text()='Login']"))
                  .click();

          WebElement toastMsgBox = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='Toastify__toast-body']/child::div[2]")));

          String toastMsg = toastMsgBox.getText();

          if (toastMsg.contains("Unable to log in"))
          {
              System.out.println("We have received the proper warning message");

              toastMsgBox.findElement(By.xpath("./following::button[@aria-label='close']"))
                      .click();


          }
          else{

              System.out.println("We haven't received proper warning message");

          }
      }
      catch (Exception e)
      {
          e.printStackTrace();

      }
    }
}
