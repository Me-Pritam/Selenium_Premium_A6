package popupspackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class HandlingFileUploadPopUpFirstWay
{
    public static void main(String[] args)
    {
      try
      {
          WebDriver driver = new ChromeDriver();

          driver.manage().window().maximize();

          driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

          driver.get("https://the-internet.herokuapp.com/upload");

          driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

          Thread.sleep(2000);

        WebElement uploadButton  = driver.findElement(By.xpath("//input[@id='file-upload']"));

        uploadButton.sendKeys("C:/Users/basic/Downloads/FINAL_OFFICAL_DAVIS.pdf");

        Thread.sleep(2000);

        uploadButton.clear();
      }
      catch (Exception e)
      {
          e.printStackTrace();

      }
    }
}
