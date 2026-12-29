package testpackage;

import org.openqa.selenium.WebDriver;
import pompackage.LogInPagePOM;
import pompackage.NavBarPOM;
import pompackage.OverLayPOM;
import utilspackage.JavaScriptUtils;
import utilspackage.BrowserUtils;
import utilspackage.JavaScriptUtils;
import utilspackage.PropertyFileUtils;

public class PerformLogInUsingPOMAndUtils
{
    public static String browser;
    public static String url;
    public static String email;
    public static String password;

    public static BrowserUtils browserUtil;
    public static PropertyFileUtils propertyUtil;
    public static JavaScriptUtils jsUtils;

    public static WebDriver driver;

    public static OverLayPOM overLay;
    public static NavBarPOM navBar;
    public static LogInPagePOM logIn;


    public static void main(String[] args) {
        try
        {
            propertyUtil = new PropertyFileUtils();

            browser = propertyUtil.getPropertyData("browser");
            url = propertyUtil.getPropertyData("url");
            email = propertyUtil.getPropertyData("email");
            password = propertyUtil.getPropertyData("password");

            browserUtil = new BrowserUtils();

            browserUtil.openBrowser(browser);
            browserUtil.maximizeBrowser();
            browserUtil.waitForPageLoad(10);
            browserUtil.openUrl(url);
            browserUtil.waitForElementsLoad(10);

            driver = browserUtil.getDriver();

            jsUtils = new JavaScriptUtils(driver);

            overLay = new OverLayPOM(driver);
            navBar = new NavBarPOM(driver);
            logIn = new LogInPagePOM(driver);

            overLay.clickOnThanksButton();
            jsUtils.clickOnElementUsingJS(navBar.getLogInButton());

            Thread.sleep(1000);
            jsUtils.writOnElementUsingJS(logIn.getEmailField(), email);
            jsUtils.writOnElementUsingJS(logIn.getPasswordField(), password);
            jsUtils.clickOnElementUsingJS(logIn.getSignInButton());


        }
        catch (Exception e) {
            e.printStackTrace();
        }

    }
}
