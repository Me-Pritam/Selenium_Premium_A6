package pompackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPagePOM
{
    @FindBy(xpath = "//button[@data-testid='add-to-cart-btn']")
    private WebElement addToCartButton;

    @FindBy(xpath = "//h2[@id='medDetailsName']")
    private WebElement productName;

    @FindBy(xpath = "//span[@id='medDetailsPrice']")
    private WebElement productPrice;


    public ProductPagePOM(WebDriver driver)
    {
        PageFactory.initElements(driver,this);
    }

    public WebElement getAddToCartButton() {
        return addToCartButton;
    }

    public WebElement getProductName() {
        return productName;
    }

    public WebElement getProductPrice() {
        return productPrice;
    }

    public void addProductToCart()
    {
        getAddToCartButton().click();
    }

    public String fetchProductName()
    {
        return getProductName().getText();
    }

    public int fetchProductPrice()
    {
        return Integer.parseInt(getProductPrice().getText().replaceAll("₹",""));
    }
}
