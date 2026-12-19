package screenshotpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;

public class CapturingElementScreenshot
{
    public static void main(String[] args)
    {
      try
      {
          WebDriver driver = new ChromeDriver();

          driver.manage().window().maximize();

          driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

          driver.get("https://www.dc.com/movies/the-batman-2022");

          WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));

          File tempFile = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//img[@id='page154-band11970-Card11971-img']")))
                                .getScreenshotAs(OutputType.FILE);

          File destFile = new File("./ScrenshotFolder/ElementSS.png");

          FileHandler.copy(tempFile,destFile);
      }
      catch (Exception e)
      {
          e.printStackTrace();
      }
    }
}
