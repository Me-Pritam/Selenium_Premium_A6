package pompackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class NavBarPOM
{
    private By companyLogo = By.id("brandLogoLink");
    private By pharmacyLink = By.id("navPharmacy");
    private By consultDoctorsLink = By.id("navDoctors");
    private By labTestLink = By.id("navDiagnostics");
    private By healthStoreLink = By.id("navDiagnostics");
    private By searchField = By.id("globalSearchInput");
    private By searchIcon = By.id("globalSearchButton");
    private By cartIcon = By.xpath("//a[@id='navCart']");
    private By logInButton = By.id("navLogin");
    private By registerButton = By.id("navRegister");

    private WebDriver driver;

    public NavBarPOM(WebDriver driver)
    {
        this.driver = driver;
    }


    public WebElement getCompanyLogo() {
        return driver.findElement(companyLogo);
    }

    public WebElement getPharmacyLink() {
        return driver.findElement(pharmacyLink);
    }

    public WebElement getConsultDoctorsLink() {
        return driver.findElement(consultDoctorsLink);
    }

    public WebElement getLabTestLink() {
        return driver.findElement(labTestLink);
    }

    public WebElement getHealthStoreLink() {
        return driver.findElement(healthStoreLink);
    }

    public WebElement getSearchField() {
        return driver.findElement(searchField);
    }

    public WebElement getSearchIcon() {
        return driver.findElement(searchIcon);
    }

    public WebElement getCartIcon() {
        return driver.findElement(cartIcon);
    }

    public WebElement getLogInButton() {
        return driver.findElement(logInButton);
    }

    public WebElement getRegisterButton() {
        return driver.findElement(registerButton);
    }

    public void clickOnCompanyLogo()
    {
        getCompanyLogo().click();
    }

    public void clickOnConsultDoctorsLink()
    {
        getConsultDoctorsLink().click();
    }
    public void clickOnLabTestLink()
    {
        getLabTestLink().click();
    }
    public void clickOnHealthStoreLink()
    {
        getHealthStoreLink().click();
    }
    public void clickOnSearchIcon()
    {
        getSearchIcon().click();
    }
    public void clickOnLogInButton()
    {
        getLogInButton().click();
    }
    public void clickOnRegisterButton()
    {
        getRegisterButton().click();
    }
    public void clickOnPharmacyLink()
    {
        getPharmacyLink().click();
    }

    public void writeInSearchInputField(String data)
    {
        getSearchField().sendKeys(data);
    }

    public void clickOnCartIcon()
    {
        getCartIcon().click();
    }

    public void searchDesiredItem(String desiredItemName)
    {
        writeInSearchInputField(desiredItemName);
        clickOnSearchIcon();
    }

    public int getAddedItemNumberInCart()
    {
       return Integer.parseInt(getCartIcon().findElement(By.xpath("./descendant::span")).getText());
    }
}
