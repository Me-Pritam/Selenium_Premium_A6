package ddtpackage;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class RegisterUsingConfigFile
{
    public static String browser;
    public static String url;
    public static String fullName;
    public static String email;
    public static String phone;
    public static String password;

    public static WebDriver driver;

    public static void main(String[] args)
    {
      try
      {

          FileInputStream fis = new FileInputStream("./src/test/resources/CommonDataFolder/Config.properties");

          Properties property = new Properties();

          property.load(fis);

          browser = property.getProperty("browser");
          url = property.getProperty("url");
          fullName = property.getProperty("fullName");
          email = property.getProperty("email");
          password = property.getProperty("password");
          phone = property.getProperty("phone");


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

              default: throw new InvalidArgumentException("Invalid Browser name");

          }

          driver.manage().window().maximize();

          driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

          driver.get(url);

          driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

          driver.findElement(By.xpath("//button[@id='restockNoticeThanksBtn']"))
                          .click();

          driver.findElement(By.id("navRegister")).click();

          driver.findElement(By.id("nameInput")).sendKeys(fullName);

          driver.findElement(By.id("emailInput")).sendKeys(email);

          driver.findElement(By.id("phoneInput")).sendKeys(phone);

          driver.findElement(By.id("passwordInput")).sendKeys(password);

          ((JavascriptExecutor)driver).executeScript("document.body.style.zoom='50%'");

          driver.findElement(By.id("termsCheckbox")).click();

          driver.findElement(By.id("registerButton")).click();



      }
      catch (IOException | NullPointerException| WebDriverException e)
      {
          e.printStackTrace();
      }
    }
}
