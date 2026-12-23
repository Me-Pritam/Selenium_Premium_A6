package ddtpackage;

import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;

public class ReadingMultiDataFromDynamicPosition
{
    public static void main(String[] args) {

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
                           System.out.print(newCell.toString()+"   ");
                       }
                   }


                }
                System.out.println();
            }

        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

    }
}
