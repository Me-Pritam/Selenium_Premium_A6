package utilspackage;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class JavaScriptUtils
{
    JavascriptExecutor executor;

    public JavaScriptUtils(WebDriver driver)
    {
        executor = (JavascriptExecutor) driver;
    }

    public void clickOnElementUsingJS(WebElement element)
    {
        executor.executeScript("arguments[0].click();",element);
    }

    public void writOnElementUsingJS(WebElement element,String data)
    {
        executor.executeScript("arguments[0].value='%s'".formatted(data),element);
    }
}
