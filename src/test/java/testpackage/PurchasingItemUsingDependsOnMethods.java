package testpackage;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
import pompackage.LogInPagePOM;
import pompackage.NavBarPOM;
import pompackage.OverLayPOM;
import pompackage.PharmacyPagePOM;
import utilspackage.BrowserUtils;
import utilspackage.JavaScriptUtils;
import utilspackage.PropertyFileUtils;

public class PurchasingItemUsingDependsOnMethods
{
    public static String browser;
    public static String url;
    public static String email;
    public static String password;
    public static String desiredProduct;

    public static BrowserUtils browserUtil;
    public static PropertyFileUtils propertyUtil;
    public static JavaScriptUtils jsUtils;

    public static WebDriver driver;

    public static OverLayPOM overLay;
    public static NavBarPOM navBar;
    public static LogInPagePOM logIn;
    public static PharmacyPagePOM pharmacy;

    @Test
    public void readConfigData()
    {
        try
        {
          propertyUtil = new PropertyFileUtils();

          browser = propertyUtil.getPropertyData("browser");
          url = propertyUtil.getPropertyData("url");
          email = propertyUtil.getPropertyData("email");
          password = propertyUtil.getPropertyData("password");
          desiredProduct = propertyUtil.getPropertyData("desiredProduct");

          browserUtil = new BrowserUtils();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    @Test(dependsOnMethods = "readConfigData")
    public void startBrowser()
    {
        browserUtil.openBrowser(browser);
        browserUtil.maximizeBrowser();
        browserUtil.waitForPageLoad(10);
        browserUtil.openUrl(url);
        browserUtil.waitForElementsLoad(10);
        driver = browserUtil.getDriver();
    }

    @Test(dependsOnMethods = "startBrowser")
    public void loadAllPages()
    {
        navBar = new NavBarPOM(driver);
        logIn = new LogInPagePOM(driver);
        overLay = new OverLayPOM(driver);
        pharmacy = new PharmacyPagePOM(driver);

        jsUtils = new JavaScriptUtils(driver);
    }

    @Test(dependsOnMethods = "loadAllPages")
    public void doLogIn()
    {
        overLay.clickOnThanksButton();

        jsUtils.clickOnElementUsingJS(navBar.getLogInButton());

        logIn.performLogIn(email,password);
    }

    @Test(dependsOnMethods = "doLogIn")
    public void searchForDesiredProduct()
    {
        navBar.clickOnPharmacyLink();
    }

    @Test(dependsOnMethods = "searchForDesiredProduct")
    public void goForDesiredProductPage()
    {
        pharmacy.goToDesiredProductPage(desiredProduct);
    }


}
