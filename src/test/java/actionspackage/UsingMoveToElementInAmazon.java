package actionspackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class UsingMoveToElementInAmazon
{
    public static void main(String[] args) {

        try
        {
            WebDriver driver = new ChromeDriver();

            driver.manage().window().maximize();

            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

            driver.get("https://www.amazon.in/");

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            Actions action = new Actions(driver);

            action.pause(Duration.ofSeconds(2))
                    .moveToElement(driver.findElement(By.xpath("//a[@data-nav-role='signin']")),150,0)
                    .pause(Duration.ofSeconds(1))
                    .scrollToElement(driver.findElement(By.xpath("//div[text()='Back to top']")))
                    .pause(Duration.ofSeconds(2))
                    .click(driver.findElement(By.xpath("//div[text()='Back to top']")))
                    .perform();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

    }
}
