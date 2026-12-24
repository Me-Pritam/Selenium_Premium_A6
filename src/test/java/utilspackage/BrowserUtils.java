package utilspackage;

import org.openqa.selenium.InvalidArgumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;

public class BrowserUtils
{
    WebDriver driver;

    public void openBrowser(String browser)
    {
        switch (browser.toLowerCase())
        {
            case "chrome":
                driver = new ChromeDriver();
                break;

            case "firefox":
                driver = new FirefoxDriver();
                break;

            case "edge":
                driver = new EdgeDriver();
                break;

            default: throw new InvalidArgumentException("Invalid browser name");
        }
    }

    public void maximizeBrowser()
    {
        driver.manage().window().maximize();
    }

    public void openUrl(String url)
    {
        driver.get(url);
    }

    public void waitForPageLoad(int num)
    {
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(num));
    }

    public void waitForElementsLoad(int num)
    {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(num));
    }

    public WebDriver getDriver()
    {
        return driver;
    }

    public void closeBrowser()
    {
        if (driver != null)
        {
            driver.quit();
        }
    }
}
