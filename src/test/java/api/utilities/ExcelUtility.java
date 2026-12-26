package api.utilities;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;

public class ExcelUtility {


    public String path;

    public ExcelUtility(String path)
    {
        this.path=path;
    }

    //This code is to get the last row count
    public int getRowCount(String sheetname) throws IOException
    {
        FileInputStream FIS  = new FileInputStream(path);
        XSSFWorkbook workbook = new XSSFWorkbook(FIS);
        XSSFSheet sheet = workbook.getSheet(sheetname);
        FIS.close();
        workbook.close();
        return sheet.getLastRowNum();

    }

    //This code is to get the last column number
    public int getCellCount(String sheetname, int rowNumber) throws IOException
    {
        FileInputStream FIS  = new FileInputStream(path);
        XSSFWorkbook workbook = new XSSFWorkbook(FIS);
        XSSFSheet sheet = workbook.getSheet(sheetname);
        Row row= sheet.getRow(rowNumber);
        FIS.close();
        workbook.close();
        return row.getLastCellNum();
    }

    public String getCellData(String sheetName,int rowNum,int colNum) throws IOException
    {
       FileInputStream FI = new FileInputStream(path);
       XSSFWorkbook workbook = new XSSFWorkbook(FI);
       XSSFSheet sheet = workbook.getSheet(sheetName);
       XSSFRow row = sheet.getRow(rowNum);
       XSSFCell cell=row.getCell(colNum);

        DataFormatter formatter = new DataFormatter();
        String data;
        try{
            data=formatter.formatCellValue(cell);
        }
        catch(Exception e)
        {
            data="";
        }
        workbook.close();
        FI.close();
        return data;
    }
}
