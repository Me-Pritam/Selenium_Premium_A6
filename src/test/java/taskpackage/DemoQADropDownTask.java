package taskpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class DemoQADropDownTask
{
    public static void main(String[] args) {

        try
        {
            WebDriver driver = new ChromeDriver();

            driver.manage().window().maximize();

            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

            driver.get("https://demoqa.com/select-menu");

            WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));

            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='withOptGroup']/descendant::div[@class=\"css-1wy0on6\"]")))
                    .click();

           List<WebElement> allOptions  = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[@id='react-select-2-listbox']/child::div/descendant::div[@class='css-10wo9uf-option']")));

           for(WebElement option : allOptions)
           {
               if (option.getText().equals("Group 1, option 2"))
               {
                   option.click();
                   break;
               }
           }
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

    }

}
