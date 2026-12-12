package dropdownpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class HandlingModernMultiSelectDropDown
{
    public static void main(String[] args)
    {
      try
      {
          WebDriver driver = new ChromeDriver();

          driver.manage().window().maximize();

          driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

          driver.get("https://demoqa.com/select-menu");

          WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

          Actions action = new Actions(driver);

          action.pause(Duration.ofSeconds(2))
                          .scrollToElement(wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='Interactions']"))))
                                  .perform();

          wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@id='react-select-4-live-region']/parent::div/descendant::*[name()='svg']")))
                  .click();

          List<String> prefferedColours = new ArrayList<>(Arrays.asList("Red","Black","Blue"));

          java.util.List<WebElement> allColours = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[@id='react-select-4-listbox']/child::div")));

          for(WebElement colour : allColours)
          {
              if (prefferedColours.contains(colour.getText()))
              {
                  colour.click();
              }
          }
      }
      catch (Exception e)
      {
          e.printStackTrace();
      }
    }
}
