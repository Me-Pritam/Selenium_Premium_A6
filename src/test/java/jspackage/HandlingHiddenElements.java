package jspackage;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class HandlingHiddenElements
{
    public static void main(String[] args) {

        try
        {
            WebDriver driver = new ChromeDriver();

            driver.manage().window().maximize();

            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

            driver.get("https://www.automationtesting.co.uk/hiddenElements.html");

            JavascriptExecutor executor = (JavascriptExecutor) driver;

            executor.executeScript("document.querySelector(\"div.col-12.col-12-small>p:nth-child(3)\").removeAttribute(\"hidden\");" +
                                         "document.querySelector(\"div#myDIV\").setAttribute('style','display: block')");


        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

    }
}
