package pompackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LogInPagePOM
{
    @FindBy(xpath = "//input[@id='emailInput']")
    private WebElement emailField;

    @FindBy(xpath = "//input[@id='passwordInput']")
    private WebElement passwordField;

    @FindBy(xpath = "//button[@id='loginButton']")
    private WebElement signInButton;


    public LogInPagePOM(WebDriver driver)
    {
        PageFactory.initElements(driver,this);
    }

    public WebElement getEmailField() {
        return emailField;
    }

    public WebElement getPasswordField() {
        return passwordField;
    }

    public WebElement getSignInButton() {
        return signInButton;
    }

    public void writeInEmailField(String email)
    {
        getEmailField().sendKeys(email);
    }

    public void writeInPasswordField(String password)
    {
        getPasswordField().sendKeys(password);
    }

    public void clickOnSignInButton()
    {
        getSignInButton().click();
    }

    public void performLogIn(String email,String password)
    {
        writeInEmailField(email);
        writeInPasswordField(password);
        clickOnSignInButton();
    }
}
