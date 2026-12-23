package ddtpackage;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class WriteNewDataInNewRow
{
    public static void main(String[] args)
    {
      try
      {

          FileInputStream fis = new FileInputStream("./src/test/resources/TestDataFolder/AnvnaHealthcareDataSets.xlsx");
          Workbook workbook = WorkbookFactory.create(fis);
          Sheet sheet = workbook.getSheet("DataSet3");
          int firstRow = sheet.getFirstRowNum();
          int lastRow = sheet.getLastRowNum();
          int firstCell = sheet.getRow(firstRow).getFirstCellNum();
          int lastCell = sheet.getRow(firstRow).getLastCellNum();
          for(int r=firstRow+1;r<=lastRow;r++)
          {
              Row newRow = sheet.getRow(r);
              if (newRow == null)
              {
                Row newAddedRow = sheet.createRow(r);
                newAddedRow.createCell(firstCell).setCellValue("Vix VepoRub");
                newAddedRow.createCell(lastCell-1).setCellValue("34");
                break;
              }
          }
          FileOutputStream fos = new FileOutputStream("./src/test/resources/TestDataFolder/AnvnaHealthcareDataSets.xlsx");
          workbook.write(fos);
          workbook.close();

      } catch (Exception e)
      {
          e.printStackTrace();
      }
    }
}
