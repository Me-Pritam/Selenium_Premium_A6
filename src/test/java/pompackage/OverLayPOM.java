package pompackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OverLayPOM
{
    By modalBox = By.xpath("//div[@id='restockNoticeModal']");

    WebDriver driver;


    public OverLayPOM(WebDriver driver)
    {
        this.driver = driver;
    }


    public void clickOnThanksButton()
    {
        driver.findElement(modalBox)
                .findElement(By.xpath("./descendant::button[@id='restockNoticeThanksBtn']"))
                .click();
    }

    public String getModalNotificationMessage()
    {
        return driver.findElement(modalBox)
                .findElement(By.xpath("./descendant::p"))
                .getText();
    }

}
