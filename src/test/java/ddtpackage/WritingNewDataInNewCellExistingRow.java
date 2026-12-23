package ddtpackage;

import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class WritingNewDataInNewCellExistingRow
{
    public static void main(String[] args)
    {
        try
        {
            FileInputStream fis = new FileInputStream("./src/test/resources/TestDataFolder/AnvnaHealthcareDataSets.xlsx");

            Workbook workbook = WorkbookFactory.create(fis);

            Sheet sheet = workbook.getSheet("DataSet2");

            int firstRow = sheet.getFirstRowNum();
            int lastRow = sheet.getLastRowNum();

            int firstCell = sheet.getRow(firstRow).getFirstCellNum();
            int lastCell = sheet.getRow(firstRow).getLastCellNum();

            for(int r=firstRow+1; r<=lastRow; r++)
            {
                for(int c=firstCell; c<lastCell; c++)
                {
                    Row newRow = sheet.getRow(r);

                    if (newRow != null)
                    {
                        Cell newCell = newRow.getCell(c);

                        if (newCell != null)
                        {
                           if (newCell.getStringCellValue().equals("pudin hara tablet"))
                           {
                               newRow.createCell(c+1).setCellValue("27");
                               break;
                           }
                        }
                    }
                }
            }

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
