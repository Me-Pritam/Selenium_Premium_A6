package dropdownpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class HandlingMultiSelectDropDown
{
    public static void main(String[] args)
    {
      try
      {
          WebDriver driver = new ChromeDriver();

          driver.manage().window().maximize();

          driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

          driver.get("https://demoapps.qspiders.com/ui/dropdown/multiSelect?sublist=1");

          driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

          Select selectMulti  = new Select(driver.findElement(By.xpath("//select[@id='select-multiple-native']")));

          if (selectMulti.isMultiple())
          {
              selectMulti.selectByVisibleText("Fjallraven - Foldsac...");

              selectMulti.selectByVisibleText("Mens Cotton Jacket...");

              selectMulti.selectByVisibleText("John Hardy Women's L...");

              selectMulti.selectByVisibleText("White Gold Plated Pr...");


          }

          Thread.sleep(2000);

//          selectMulti.deselectByVisibleText("Fjallraven - Foldsac...");

//          selectMulti.deselectAll();


          java.util.List<WebElement> allSelectedOptions  = selectMulti.getAllSelectedOptions();

          for(WebElement option : allSelectedOptions)
          {
              option.click();
          }
      }
      catch (Exception e)
      {
          e.printStackTrace();
      }
    }
}
