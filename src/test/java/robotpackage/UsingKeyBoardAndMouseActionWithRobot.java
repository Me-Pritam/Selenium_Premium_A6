package robotpackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.awt.*;
import java.awt.event.KeyEvent;

public class UsingKeyBoardAndMouseActionWithRobot
{
    public static void main(String[] args) {

        try
        {
            Robot robot = new Robot();

            Thread.sleep(2000);

            robot.keyPress(KeyEvent.VK_ALT);
            robot.keyPress(KeyEvent.VK_TAB);
            robot.delay(200);
            robot.keyRelease(KeyEvent.VK_TAB);
            robot.keyRelease(KeyEvent.VK_ALT);

            robot.delay(2000);

            robot.mouseWheel(20);

            robot.delay(2000);

            robot.mouseWheel(-20);
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

    }
}
