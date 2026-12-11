package dropdownpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class HandlingBasicDropDownAmazon
{
    public static void main(String[] args) {

        try {
            WebDriver driver = new ChromeDriver();

            driver.manage().window().maximize();

            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

            driver.get("https://www.amazon.in/");

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"))
                    .sendKeys("Soft Toys");

            driver.findElement(By.xpath("//input[@id='nav-search-submit-button']"))
                    .click();

            Select select = new Select(driver.findElement(By.xpath("//select[@id='s-result-sort-select']")));

//            select.selectByVisibleText("Price: Low to High");
//
            List<WebElement> allOptions  = select.getOptions();

            for(WebElement option : allOptions)
            {
                if (option.getText().equals("Price: Low to High"))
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
