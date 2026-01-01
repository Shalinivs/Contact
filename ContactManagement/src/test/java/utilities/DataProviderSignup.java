package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviderSignup {

	@DataProvider(name = "SignUpData")
    public String[][] getSignUpData() throws IOException {

       
       String path = System.getProperty("user.dir") + "\\testdata\\ContactData.xlsx";

        String sheet = "Sheet2";

        int rowCount = ExcelUtils.getRowCount(path, sheet);
        int colCount = ExcelUtils.getCellCount(path, sheet, 0);


        String data[][] = new String[rowCount - 1][colCount];

        
        int dataRow = 0;
        for (int i = 1; i < rowCount; i++) { // ✅ FIXED LOOP
            for (int j = 0; j < colCount; j++) {
                data[dataRow][j] = ExcelUtils.getCellData(path, sheet, i, j);
            }
            dataRow++;
        }
        return data;
    }
	
	
	
	
	
	
}
