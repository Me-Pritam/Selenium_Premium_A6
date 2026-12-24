package ddtpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utilspackage.ActionsUtil;
import utilspackage.BrowserUtils;
import utilspackage.PropertyFileUtils;

public class LogInUsingUtils
{
    public static String browser;
    public static String url;
    public static String email;
    public static String password;

    public static PropertyFileUtils property;
    public static BrowserUtils browserUtils;
    public static ActionsUtil actions;

    public static WebDriver driver;


    public static void main(String[] args)
    {
        try
        {
          property = new PropertyFileUtils();

          browser = property.getPropertyData("browser");
          url = property.getPropertyData("url");
          email = property.getPropertyData("email");
          password = property.getPropertyData("password");

          browserUtils = new BrowserUtils();

          browserUtils.openBrowser(browser);

          browserUtils.maximizeBrowser();

          browserUtils.waitForPageLoad(10);

          browserUtils.openUrl(url);

          browserUtils.waitForElementsLoad(10);

          driver = browserUtils.getDriver();

          actions = new ActionsUtil(driver);

          actions.clickOnElement(driver.findElement(By.xpath("//button[@id='restockNoticeThanksBtn']")));

          WebElement logInButton = driver.findElement(By.xpath("//a[@id='navLogin']"));

          WebElement usernameField = driver.findElement(By.xpath("//input[@id='emailInput']"));

          WebElement passwordField = driver.findElement(By.xpath("//input[@id='passwordInput']"));

          WebElement signButton = driver.findElement(By.xpath("//button[@id='loginButton']"));


          actions.clickOnElement(logInButton);

          actions.writeInInputField(usernameField,email);

          actions.writeInInputField(passwordField,password);

          actions.clickOnElement(signButton);

        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

    }
}
