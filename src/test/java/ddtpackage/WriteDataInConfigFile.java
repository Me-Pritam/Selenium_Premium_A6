package ddtpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.InvalidArgumentException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.time.Duration;
import java.util.Properties;

public class WriteDataInConfigFile
{
    public static String browser;
    public static String url;
    public static String fullName;
    public static String email;
    public static String phone;
    public static String password;

    public static WebDriver driver;

    public static void main(String[] args) {
        try {

            FileInputStream fis = new FileInputStream("./src/test/resources/CommonDataFolder/Config.properties");

            Properties property = new Properties();

            property.load(fis);

            browser = property.getProperty("browser");
            url = property.getProperty("url");
            fullName = property.getProperty("fullName");
            email = property.getProperty("email");
            password = property.getProperty("password");
            phone = property.getProperty("phone");


            switch (browser.toLowerCase()) {
                case "chrome":

                    driver = new ChromeDriver();
                    break;

                case "firefox":

                    driver = new FirefoxDriver();
                    break;

                case "edge":

                    driver = new EdgeDriver();
                    break;

                default:
                    throw new InvalidArgumentException("Invalid Browser name");

            }

            driver.manage().window().maximize();

            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

            driver.get(url);

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

            driver.findElement(By.xpath("//button[@id='restockNoticeThanksBtn']"))
                            .click();

            driver.findElement(By.xpath("//a[@id='navLogin']")).click();

            driver.findElement(By.xpath("//input[@id='emailInput']"))
                    .sendKeys(email);

            driver.findElement(By.xpath("//input[@id='passwordInput']"))
                    .sendKeys(password);

            ((JavascriptExecutor)driver).executeScript("document.body.style.zoom='50%'");

            driver.findElement(By.xpath("//button[contains(.,'Sign In')]"))
                    .click();

            driver.findElement(By.xpath("//a[@id='navPharmacy']")).click();

            driver.findElement(By.xpath("//div[@id='medicinesContainer']/child::div[1]/descendant::h6/child::a"))
                    .click();

            java.lang.String desiredProductName = driver.findElement(By.xpath("//h2[@id='medDetailsName']")).getText();


            property.setProperty("DesiredProduct",desiredProductName);

            FileOutputStream fos = new FileOutputStream("./src/test/resources/Config.properties");

            property.store(fos,"Added Desired Item new by SDET Pritam");

        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }

}
