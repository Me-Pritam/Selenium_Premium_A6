package pompackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class POMFactory
{
    public LogInPagePOM logInPage;
    public NavBarPOM navBar;
    public OverLayPOM overLay;
    public CartPagePOM cartPage;
    public ProductPagePOM productPage;
    public PharmacyPagePOM pharmacyPage;

    public POMFactory(WebDriver driver)
    {
        loadAllPages(driver);
    }

    public void loadAllPages(WebDriver driver)
    {
         logInPage = new LogInPagePOM(driver);
         navBar = new NavBarPOM(driver);
         overLay = new OverLayPOM(driver);
         cartPage = new CartPagePOM(driver);
         productPage = new ProductPagePOM(driver);
         pharmacyPage = new PharmacyPagePOM(driver);
    }


}
