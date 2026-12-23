package ddtpackage;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class RemovingExistingRow
{
    public static void main(String[] args)
    {
      try
      {
          FileInputStream fis = new FileInputStream("./src/test/resources/TestDataFolder/AnvnaHealthcareDataSets.xlsx");

          Workbook workbook = WorkbookFactory.create(fis);

          Sheet sheet = workbook.getSheet("NewCreatedsheet1");

          sheet.removeRow(sheet.getRow(0));

          FileOutputStream fos = new FileOutputStream("./src/test/resources/TestDataFolder/AnvnaHealthcareDataSets.xlsx");

          workbook.write(fos);

          workbook.close();
      }
      catch (Exception e)
      {
          e.printStackTrace();
      }
    }
}
