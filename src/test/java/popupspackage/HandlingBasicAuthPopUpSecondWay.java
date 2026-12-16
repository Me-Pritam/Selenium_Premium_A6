package popupspackage;

import org.openqa.selenium.Credentials;
import org.openqa.selenium.HasAuthentication;
import org.openqa.selenium.UsernameAndPassword;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.net.URI;
import java.time.Duration;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class HandlingBasicAuthPopUpSecondWay
{
    public static void main(String[] args)
    {
     try
     {

         WebDriver driver = new ChromeDriver();

         HasAuthentication auth = (HasAuthentication)driver;

         auth.register(new Supplier<Credentials>() {
             @Override
             public Credentials get() {
                 return new UsernameAndPassword("admin","vinothqa");
             }
         });

         driver.manage().window().maximize();

         driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));

         driver.get("https://vinothqaacademy.com/basic-auth-demo/protected/");
     }
     catch (Exception e)
     {
         e.printStackTrace();
     }
    }
}
