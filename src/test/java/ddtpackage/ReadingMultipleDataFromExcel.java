package ddtpackage;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;

public class ReadingMultipleDataFromExcel
{
    public static void main(String[] args) {

        try
        {
            FileInputStream fis = new FileInputStream("./src/test/resources/TestDataFolder/AnvnaHealthcareDataSets.xlsx");

            Workbook workbook= WorkbookFactory.create(fis);

            Sheet sheet = workbook.getSheet("MedicineNames");

            int lastRow = sheet.getLastRowNum();

            int lastCell = sheet.getRow(0).getLastCellNum();

            for(int r=1;r<=lastRow;r++)
            {
                for(int c=0;c<lastCell;c++)
                {
                    String data = sheet.getRow(r).getCell(c).toString();

                    System.out.print(data+"   ");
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
