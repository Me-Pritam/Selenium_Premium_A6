package pompackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CartPagePOM
{
    @FindBy(xpath = "//div[@data-testid='cart-items-card']/descendant::div[@data-testid='cart-row']")
    private List<WebElement> allCartProducts;

    @FindBy(xpath = "//div[@id='cartSummaryCard']")
    private WebElement orderSummerCard;

    public CartPagePOM(WebDriver driver)
    {
        PageFactory.initElements(driver,this);
    }

    public List<WebElement> getAllCartProducts() {
        return allCartProducts;
    }

    public WebElement getOrderSummerCard() {
        return orderSummerCard;
    }

    public int getCountOfAddedProductsInCart()
    {
        return getAllCartProducts().size();
    }

    public String getAddedProductName()
    {
        String name=null;

        for(WebElement card : getAllCartProducts())
        {
            name = card.findElement(By.xpath("./descendant::h6[@data-testid='cart-item-name']")).getText();
        }

        return name;
    }
}
