package actionspackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class UsingDragAndDrop
{
    public static void main(String[] args)
    {
      try
      {
          WebDriver driver = new ChromeDriver();

          driver.manage().window().maximize();

          driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

          driver.get("https://demoqa.com/droppable/");

          driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

          Actions action = new Actions(driver);

          WebElement draggableElement = driver.findElement(By.xpath("//div[@id='draggable']"));

          WebElement dropBox = driver.findElement(By.xpath("//div[@id='droppable']"));

//          action.pause(Duration.ofSeconds(2))
//                  .dragAndDrop(draggableElement,dropBox)
//                  .perform();

          action.pause(Duration.ofSeconds(2))
                  .dragAndDropBy(draggableElement,50,40)
                  .pause(Duration.ofSeconds(1))
                  .dragAndDropBy(draggableElement,-20,-40)
                  .pause(Duration.ofSeconds(1))
                  .dragAndDropBy(draggableElement,-80,0)
                  .perform();


      }
      catch (Exception e)
      {
          e.printStackTrace();
      }
    }
}
