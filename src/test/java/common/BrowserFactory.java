package common;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.edge.EdgeDriver;

import org.testng.annotations.BeforeSuite;

public class BrowserFactory {

	public WebDriver driver;

	@BeforeSuite

	public void setup() {

		String browser1="edge";

		if (browser1.equalsIgnoreCase("chrome")) {

			System.setProperty("webdriver.chrome.driver", "driver\\chromedriver.exe");

			driver = new ChromeDriver();


		}

		else if (browser1.equalsIgnoreCase("edge")) {

			System.setProperty("webdriver.edge.driver", "driverE\\msedgedriver.exe");

			driver = new EdgeDriver();

		}

		else {

			System.out.println("Invalid Browser");

			driver.close();

		}

	}

}

 