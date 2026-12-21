package ddtpackage;

import java.io.FileInputStream;
import java.util.Properties;

public class ReadConfigDataFromFile
{
    public static void main(String[] args)
    {
      try
      {
          FileInputStream fis = new FileInputStream("./src/test/resources/Config.properties");

          Properties property = new Properties();

          property.load(fis);

          System.out.println(property.getProperty("url"));
      }
      catch (Exception e)
      {
          e.printStackTrace();
      }
    }
}
