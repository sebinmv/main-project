package basepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class baseclass {

	
	public static ExtentReports extent;
	public static ExtentTest test;
	public static WebDriver driver;
	
	public String url = "https://automationteststore.com/";
	
	@BeforeSuite
	public void browser_launch()
	{
		
		driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		
		extent = reporterclass.sevi();
	}
	
	@AfterSuite
	public void end()
	{
		driver.quit();
		extent.flush();
	}
}
