package ddtpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilspackage.*;

import java.time.Duration;

public class LogInUsingUtils
{
    public static String browser;
    public static String url;
    public static String email;
    public static String password;

    public static PropertyFileUtils property;
    public static BrowserUtils browserUtils;
    public static ActionsUtil actions;
    public static JavaScriptUtils jsUtils;

    public static ExcelUtils excelUtils;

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

          browserUtils.waitForElementsLoad(20);

          driver = browserUtils.getDriver();

          actions = new ActionsUtil(driver);

          jsUtils = new JavaScriptUtils(driver);

          excelUtils = new ExcelUtils();

         jsUtils.clickOnElementUsingJS(driver.findElement(By.xpath("//button[@id='restockNoticeThanksBtn']")));

          WebElement logInButton = driver.findElement(By.xpath("//a[@href='login']"));

          jsUtils.clickOnElementUsingJS(logInButton);

          WebElement usernameField = driver.findElement(By.xpath("//input[@id='emailInput']"));

          WebElement passwordField = driver.findElement(By.xpath("//input[@id='passwordInput']"));

          WebElement signButton = driver.findElement(By.xpath("//button[@id='loginButton']"));


          actions.writeInInputField(usernameField,email);

          actions.writeInInputField(passwordField,password);

          actions.clickOnElement(signButton);

          WebElement pharmacyLink = driver.findElement(By.xpath("//a[@id='navPharmacy']"));

          actions.clickOnElement(pharmacyLink);


          int firstMedicineCount = excelUtils.getFirstRowCount("MedicineNames");
          int lastMedicineCount = excelUtils.getLastRowCount("MedicineNames");

          for(int r=firstMedicineCount+1;r<=lastMedicineCount;r++)
          {
              WebElement searchBar = driver.findElement(By.xpath("//input[@name='search']"));

              WebElement searchButton = driver.findElement(By.xpath("//button[@id='medSearchSubmit']"));

              jsUtils.writOnElementUsingJS(searchBar,excelUtils.getCellData("MedicineNames",r,0));

              jsUtils.clickOnElementUsingJS(searchButton);

              String data = driver.findElement(By.xpath("//div[@data-testid='medicine-card']/descendant::span[@data-testid='med-price']")).getText();

              excelUtils.writeDataInExistingCell("MedicineNames",r,1,data);

              searchBar = driver.findElement(By.xpath("//input[@name='search']"));

              Thread.sleep(2000);

              WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

              wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(searchBar)));

              jsUtils.clickOnElementUsingJS(searchBar);

              jsUtils.writOnElementUsingJS(searchBar,"");
          }



        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

    }
}
