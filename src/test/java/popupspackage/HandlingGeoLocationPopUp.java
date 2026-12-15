package popupspackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class HandlingGeoLocationPopUp
{
    public static void main(String[] args)
    {
      try
      {
          Map<String,Object> expVals = new HashMap<>();

          expVals.put("profile.default_content_setting_values.geolocation",1);

          ChromeOptions options = new ChromeOptions();

          options.setExperimentalOption("prefs",expVals);

          WebDriver driver = new ChromeDriver(options);

          driver.manage().window().maximize();

          driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));

          driver.get("https://practice.expandtesting.com/geolocation#google_vignette");

          driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

          driver.findElement(By.xpath("//button[@id='geoBtn']"))
                  .click();
      }
      catch (Exception e)
      {
          e.printStackTrace();
      }
    }
}
