package pompackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class PharmacyPagePOM
{
    @FindBy(xpath = "//input[@id='medSearchInput']")
    private WebElement productSearchBar;

    @FindBy(xpath = "//button[@id='medSearchSubmit']")
    private WebElement searchButton;

    @FindBy(xpath = "//div[@id='medicinesContainer']/descendant::div[@data-testid='medicine-card']")
    private List<WebElement> searchedMedicineList;

    public PharmacyPagePOM(WebDriver driver)
    {
        PageFactory.initElements(driver,this);
    }

    public WebElement getProductSearchBar() {
        return productSearchBar;
    }

    public List<WebElement> getSearchedMedicineList() {
        return searchedMedicineList;
    }

    public WebElement getSearchButton() {
        return searchButton;
    }

    public void writeProductNameInSearchBar(String name)
    {
        getProductSearchBar().sendKeys(name);
    }

    public void clickOnSearchButton()
    {
        getSearchButton().click();
    }

    public void searchDesiredMedicine(String name)
    {
        writeProductNameInSearchBar(name);
        clickOnSearchButton();
    }

    public void goToDesiredProductPage(String productName)
    {
        for(WebElement itemCard : getSearchedMedicineList())
        {
            String actualProductName= itemCard.findElement(By.xpath(".//descendant::h6")).getText();

            if (actualProductName.equals(productName))
            {
                itemCard.findElement(By.xpath(".//descendant::h6")).click();
                break;
            }
        }
    }

    public void addDesiredProductToCart(String productName)
    {
        for(WebElement itemCard : getSearchedMedicineList())
        {
            String actualProductName= itemCard.findElement(By.xpath(".//descendant::h6")).getText();

            if (actualProductName.equals(productName))
            {
                itemCard.findElement(By.xpath(".//descendant::button[@data-testid='add-cart-btn']")).click();
                break;
            }
        }
    }
}
