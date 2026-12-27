package api.utilities;

import org.testng.annotations.DataProvider;

import java.io.IOException;

public class DataProviders {

    @DataProvider(name="Data")
    public String[][] getAllData() throws IOException {
        String path = System.getProperty("user.dir")+"//testData//Userdata.xlsx";
        ExcelUtility excelUtility = new ExcelUtility(path);

        int rowCount = excelUtility.getRowCount("Sheet1");
        int colCount = excelUtility.getCellCount("Sheet1",1);

        String apidata[][] = new String[rowCount][colCount];

        for(int i=1;i<=rowCount;i++)
        {
            for(int j=0;j<colCount;j++)
            {
                apidata[i-1][j] = excelUtility.getCellData("Sheet1",i,j);
            }
        }
        return apidata;
    }
    @DataProvider(name="Username")
    public String[] getUserNames() throws IOException {
        String path = System.getProperty("user.dir")+"//testData//Userdata.xlsx";
        ExcelUtility excelUtility = new ExcelUtility(path);

        int rownum = excelUtility.getRowCount("Sheet1");
        String apidata[]=new String[rownum];
        for(int i=1;i<=rownum;i++)
        {
            apidata[i-1]=excelUtility.getCellData("Sheet1",i,1);
        }
        return apidata;
    }
}
