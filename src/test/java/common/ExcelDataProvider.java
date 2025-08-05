package common;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.*;

import org.testng.annotations.DataProvider;

public class ExcelDataProvider {
//	 
		@DataProvider(name = "excelData")
		public Object[][] excelDataProvider() throws IOException
		{
			String excelPath = "C:\\Users\\suppalakeerthi.sri\\eclipse-workspace\\SwagLabs\\excel\\Book.xlsx";
			FileInputStream fis = new FileInputStream(excelPath);
			Workbook wb = new XSSFWorkbook(fis);
			Sheet s = wb.getSheetAt(0);
		}
//		
//			
//			
//			int rc = s.getLastRowNum()+1;
//			Object[][] data = new Object[rc][2];
//			
//			for(int i=0;i<rc;i++)
//			{
//				Row r = s.getRow(i);
//				if(r == null || r.getCell(0) == null || r.getCell(i) == null )
//					continue;
//				
//				data[i][0] = r.getCell(0).toString();
//				data[i][1] = r.getCell(1).toString();
//			}
//			
//			wb.close();
//			fis.close();
//			return data;
//		}
		
}
