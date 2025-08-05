package testcases;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import common.BrowserFactory;
import elements.LoginElements;

public class ExcelSheet {
	WebDriver d;
	
	@BeforeMethod
	public void init()
	{
		BrowserFactory b = new BrowserFactory();
		b.launchBrowser();
		d.get("https://www.saucedemo.com");
	}
	
	@Test(dataProvider = "excelData",dataProviderClass = common.ExcelDataProvider.class)
	public void testExcel(String username, String pwd)
	{
		
//		setup("chrome", "https://www.saucedemo.com");
		LoginElements le = new LoginElements(d);
		le.setUsername(username);
		le.setPassword(pwd);
		le.clickLogin();
	}
}
 
