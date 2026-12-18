package jspackage;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class HandlingDisabledElement
{
    public static void main(String[] args) {

        try
        {
            WebDriver driver = new ChromeDriver();

            driver.manage().window().maximize();

            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

            driver.get("https://demoapps.qspiders.com/ui/button/buttonDisabled?sublist=4");

            JavascriptExecutor executor = (JavascriptExecutor) driver;

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            WebElement checkBox  = driver.findElement(By.cssSelector("input#submit"));

            executor.executeScript("arguments[0].removeAttribute('disabled');arguments[1].click()",checkBox,checkBox);
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

    }
}
