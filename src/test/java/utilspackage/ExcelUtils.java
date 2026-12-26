package utilspackage;

import org.apache.commons.collections4.functors.ExceptionPredicate;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class ExcelUtils
{

    FileInputStream fis;

    FileOutputStream fos;

    Workbook workbook;

//    public ExcelUtils() throws Exception
//    {
//        fis = new FileInputStream("./src/test/resources/TestDataFolder/AnvnaHealthcareDataSets.xlsx");
//
//        workbook = WorkbookFactory.create(fis);
//
//
//    }

//    public ExcelUtils getExcelInstance() throws Exception
//    {
//        return new ExcelUtils();
//    }

    public String getCellData(String sheetName,int rowNum, int cellNum) throws Exception
    {

        fis = new FileInputStream("./src/test/resources/TestDataFolder/AnvnaHealthcareDataSets.xlsx");

        workbook = WorkbookFactory.create(fis);

        return workbook.getSheet(sheetName).getRow(rowNum).getCell(cellNum).toString();
    }

    public int getFirstRowCount(String sheetName) throws Exception
    {
        fis = new FileInputStream("./src/test/resources/TestDataFolder/AnvnaHealthcareDataSets.xlsx");

        workbook = WorkbookFactory.create(fis);

        return workbook.getSheet(sheetName).getFirstRowNum();
    }

    public int getLastRowCount(String sheetName) throws Exception
    {
        fis = new FileInputStream("./src/test/resources/TestDataFolder/AnvnaHealthcareDataSets.xlsx");

        workbook = WorkbookFactory.create(fis);

        return workbook.getSheet(sheetName).getLastRowNum();
    }

    public int getFirstCellOfRow(String sheetName, int rowNum) throws Exception
    {
        fis = new FileInputStream("./src/test/resources/TestDataFolder/AnvnaHealthcareDataSets.xlsx");

        workbook = WorkbookFactory.create(fis);
        return workbook.getSheet(sheetName).getRow(rowNum).getFirstCellNum();
    }

    public int getLastCellOfRow(String sheetName, int rowNum) throws Exception
    {
        fis = new FileInputStream("./src/test/resources/TestDataFolder/AnvnaHealthcareDataSets.xlsx");

        workbook = WorkbookFactory.create(fis);
        return workbook.getSheet(sheetName).getRow(rowNum).getLastCellNum();
    }

    public void writeDataInExistingCell(String sheetName, int rowNum, int cellNum, String data) throws Exception
    {
        fis = new FileInputStream("./src/test/resources/TestDataFolder/AnvnaHealthcareDataSets.xlsx");

        workbook = WorkbookFactory.create(fis);

        workbook.getSheet(sheetName).getRow(rowNum).getCell(cellNum).setCellValue(data);

        fos = new FileOutputStream("./src/test/resources/TestDataFolder/AnvnaHealthcareDataSets.xlsx");

        workbook.write(fos);

        workbook.close();
    }

    public void writeDataInNewCell(String sheetName, int rowNum, int cellNum, String data) throws Exception
    {
        fis = new FileInputStream("./src/test/resources/TestDataFolder/AnvnaHealthcareDataSets.xlsx");

        workbook = WorkbookFactory.create(fis);

        fos = new FileOutputStream("./src/test/resources/TestDataFolder/AnvnaHealthcareDataSets.xlsx");

        workbook.getSheet(sheetName).getRow(rowNum).createCell(cellNum).setCellValue(data);

        workbook.write(fos);

        workbook.close();
    }
}
