package taskpackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class OpeningIncognito
{
    public static void main(String[] args) {

        try
        {
            ChromeOptions options = new ChromeOptions();

            options.addArguments("--incognito");

            WebDriver driver = new ChromeDriver(options);

            driver.get("https://chat.qspiders.com/");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

}
