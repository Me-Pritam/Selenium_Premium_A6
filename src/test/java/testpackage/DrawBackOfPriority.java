package testpackage;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class DrawBackOfPriority
{

    @Test(dependsOnMethods = "goToCart",enabled = false)
    public void purchaseMedicine()
    {
        Reporter.log("The Medicine is purchased",true);
    }


    @Test
    public void startBrowser()
    {
        Reporter.log("The Browser is started",true);
    }

    @Test(dependsOnMethods = "goToUrl")
    public void doLogIn()
    {
        Reporter.log("The LogIn is successful",true);
    }

    @Test(dependsOnMethods = "startBrowser")
    public void goToUrl()
    {
        Reporter.log("The WebApp is started",true);
    }

    @Test(dependsOnMethods = "doLogIn")
    public void goToPharmacy()
    {
        Reporter.log("The Pharmacy is opened",true);
    }



    @Test(dependsOnMethods = "addMedicineToCart")
    public void goToCart()
    {
        Reporter.log("The Cart Page is opened",true);
    }


    @Test(dependsOnMethods = "goToPharmacy")
    public void searchMedicine()
    {
        Reporter.log("The Desired medicine is searched",true);
    }

    @Test(dependsOnMethods = "searchMedicine")
    public void addMedicineToCart()
    {
        Reporter.log("The Desired medicine is added to cart",true);
    }
}



