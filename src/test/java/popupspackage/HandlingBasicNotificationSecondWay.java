package popupspackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class HandlingBasicNotificationSecondWay
{
    public static void main(String[] args)
    {
        try
        {
            Map<String, Object> prefs = new HashMap<>();

            prefs.put("profile.default_content_setting_values.notifications",2);

            ChromeOptions options = new ChromeOptions();

            options.setExperimentalOption("prefs",prefs);

            WebDriver driver = new ChromeDriver(options);

            driver.manage().window().maximize();

            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));

            driver.get("https://www.easemytrip.com/flights");

        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
}
