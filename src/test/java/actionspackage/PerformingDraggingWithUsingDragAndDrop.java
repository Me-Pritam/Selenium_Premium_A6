package actionspackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class PerformingDraggingWithUsingDragAndDrop
{
    public static void main(String[] args) {

        try
        {
            WebDriver driver = new ChromeDriver();

            driver.manage().window().maximize();

            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

            driver.get("https://jqueryui.com/droppable/");

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            Actions action = new Actions(driver);

            driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@src='/resources/demos/droppable/default.html']")));

            action.clickAndHold(driver.findElement(By.xpath("//div[@id='draggable']")))
                    .moveToElement(driver.findElement(By.xpath("//div[@id='droppable']")))
                    .release()
                    .perform();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

    }
}
