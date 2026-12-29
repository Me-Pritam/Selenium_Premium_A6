package testpackage;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class FirstTestScript
{
    @Test(priority = 3)
    public void b()
    {
        Reporter.log("This is Method B",true);
    }

    @Test(priority = 1)
    public void c()
    {
        Reporter.log("This is Method C",true);
    }

    @Test(priority = 2)
    public void a()
    {
        Reporter.log("This is Method A",true);
    }
}
