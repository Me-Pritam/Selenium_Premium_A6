package popupspackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HandlingBasicNotificationPopUp
{
    public static void main(String[] args)
    {
       try
       {
           ChromeOptions options = new ChromeOptions();

           options.addArguments("--disable-notifications","--headlessV");

           WebDriver driver = new ChromeDriver(options);

           driver.get("https://www.easemytrip.com/flights/");
       }
       catch (Exception e)
       {
           e.printStackTrace();
       }
    }
}
