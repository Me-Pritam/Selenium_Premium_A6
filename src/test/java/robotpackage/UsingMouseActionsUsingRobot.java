package robotpackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.awt.*;
import java.awt.event.KeyEvent;

public class UsingMouseActionsUsingRobot
{
    public static void main(String[] args)
    {
      try
      {
          Robot robot = new Robot();

          robot.delay(2000);

          robot.mousePress(KeyEvent.BUTTON3_DOWN_MASK);
          robot.mouseRelease(KeyEvent.BUTTON3_DOWN_MASK);

          robot.delay(2000);
          robot.mouseMove(1000,0);
          robot.delay(2000);
          robot.mouseMove(200,0);
          robot.delay(2000);
          robot.mouseMove(-300,400);
          robot.delay(2000);
          robot.mouseMove(400,200);

      }
      catch (Exception e)
      {
          e.printStackTrace();
      }
    }
}
