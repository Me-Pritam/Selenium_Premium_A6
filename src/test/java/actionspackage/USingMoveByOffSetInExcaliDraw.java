package actionspackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import javax.swing.*;
import java.time.Duration;

public class USingMoveByOffSetInExcaliDraw
{
    public static void main(String[] args) {

        try
        {
            WebDriver driver = new ChromeDriver();

            driver.manage().window().maximize();

            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

            driver.get("https://excalidraw.com/");

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            Actions actions  = new Actions(driver);

            actions.pause(Duration.ofSeconds(2))
                    .click(driver.findElement(By.xpath("//button[@aria-label='Draw']")))
                    .pause(Duration.ofSeconds(2))
                    .moveByOffset(-200,100)
                    .click()
                    .pause(Duration.ofSeconds(1))
                    .moveByOffset(200,0)
                    .click()
                    .perform();
        }
        catch (Exception e)
        {
            e.printStackTrace();

        }

    }
}
