package popupspackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class HandlingToastPopUp
{
    public static void main(String[] args) {

        try
        {
            WebDriver driver = new ChromeDriver();

            driver.manage().window().maximize();

            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

            driver.get("https://design.dev/templates/components/toast-notification-stack/");

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@src='demo.html']")));

            driver.findElement(By.xpath("//button[@data-type='success']")).click();

            WebElement toastBox = driver.findElement(By.xpath("//div[@class='toast-item']"));


            System.out.println(toastBox.findElement(By.xpath("./child::div[@class='toast-body']"))
                    .getText());

            toastBox.findElement(By.xpath("./child::button")).click();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

    }
}
