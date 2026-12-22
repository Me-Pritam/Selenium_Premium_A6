package ddtpackage;

import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;

public class ReadingSingleCellDataFromExcel
{
    public static void main(String[] args)
    {
      try
      {
          FileInputStream fis = new FileInputStream("./src/test/resources/TestDataFolder/AnvnaHealthcareDataSets.xlsx");

          Workbook workbook = WorkbookFactory.create(fis);

          Sheet sheet = workbook.getSheet("MedicineNames");

          Row row  = sheet.getRow(1);

          Cell cell = row.getCell(0);

          System.out.println(cell.getStringCellValue());
      }
      catch (Exception e)
      {
          e.printStackTrace();
      }
    }
}
