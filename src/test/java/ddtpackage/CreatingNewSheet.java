package ddtpackage;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class CreatingNewSheet
{
    public static void main(String[] args)
    {
       try
       {
           FileInputStream fis = new FileInputStream("./src/test/resources/TestDataFolder/AnvnaHealthcareDataSets.xlsx");
           Workbook workbook = WorkbookFactory.create(fis);
           Sheet sheet = workbook.createSheet("NewCreatedsheet1");
           Row newCreatedRow = sheet.createRow(0);
           newCreatedRow.createCell(0).setCellValue("FirstData");
           newCreatedRow.createCell(1).setCellValue("SecondsData");

           FileOutputStream fos = new FileOutputStream("./src/test/resources/TestDataFolder/AnvnaHealthcareDataSets.xlsx");

           workbook.write(fos);
       }
       catch (Exception e)
       {
           e.printStackTrace();
       }
    }
}
