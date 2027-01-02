package testpackage;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
import pompackage.*;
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

    public static POMFactory pomFactory;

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
        pomFactory = new POMFactory(driver);
        jsUtils = new JavaScriptUtils(driver);
    }

    @Test(dependsOnMethods = "loadAllPages")
    public void doLogIn()
    {
        pomFactory.overLay.clickOnThanksButton();

        jsUtils.clickOnElementUsingJS(pomFactory.navBar.getLogInButton());

        pomFactory.logInPage.performLogIn(email,password);
    }

    @Test(dependsOnMethods = "doLogIn")
    public void goToPharmacy()
    {
        pomFactory.navBar.clickOnPharmacyLink();
    }

    @Test(dependsOnMethods = "goToPharmacy")
    public void addDesiredProductInCart()
    {
        pomFactory.pharmacyPage.addDesiredProductToCart(desiredProduct);
    }

//    @Test(dependsOnMethods = "goForDesiredProductPage",enabled = false)
//    public void addDesiredProductToCart()
//    {
//        pomFactory.productPage.addProductToCart();
//    }






}
