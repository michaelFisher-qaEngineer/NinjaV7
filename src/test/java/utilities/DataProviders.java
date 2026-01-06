package utilities;

import org.testng.annotations.DataProvider;

import java.io.FileReader;
import java.util.Properties;

public class DataProviders {
	public Properties properties;
	
    @DataProvider(name = "LoginData")
    public Object[][] getData() throws Exception {
    	FileReader file = new FileReader(".//src//test//resources//config.properties");
		properties = new Properties();
		properties.load(file);
        String filePath = System.getProperty("user.dir") + "//testData//" + properties.getProperty("dataFile");
        String sheetName = properties.getProperty("sheetName");

        ExcelUtility excel = new ExcelUtility(filePath);

        int rowCount = excel.getRowCount(sheetName);
        int colCount = excel.getCellCount(sheetName, 0);

        Object[][] data = new String[rowCount][colCount];

        // Start from row 1 to skip header
        for (int i = 1; i <= rowCount; i++) {
            for (int j = 0; j < colCount; j++) {
                data[i - 1][j] = excel.getCellData(sheetName, i, j);
            }
        }
        return data;
    }
}
