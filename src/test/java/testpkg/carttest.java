package testpkg;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.baseclass;
import basepkg.reporterclass;
import pagepkg.cartpage;
import pagepkg.homepage;
import pagepkg.logregpage;
import pagepkg.myaccountpage;
import pagepkg.productpage;

public class carttest extends baseclass{
	
	
	homepage home;
	logregpage lr;
	myaccountpage acc;
	productpage pro;
	cartpage crt;
	
	
	
	@Test(priority=1)
	public void itemsincartvalidation() throws IOException, InterruptedException
	{
		driver.get("https://automationteststore.com/index.php?rt=checkout/cart");
		test=extent.createTest("Cart Items Validation Test");
		crt = new cartpage(driver);
		WebElement x = crt.itemsincart();
		if(x.isDisplayed())
		{
			test.pass("Successfully Validated");
		}
		else
		{
			String screenshotname="Cart Items Validation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Validation failed");
			Assert.fail("Validation failed");
		}
	}
	
	
	
	
	@Test(priority=3)
	public void quantityfieldvaluechange() throws IOException, InterruptedException
	{
		test=extent.createTest("Quantity Change Validation Test");
		crt = new cartpage(driver);
		String actualvalue=crt.quantitycheck("3");
		crt.updatebtn();
		if(actualvalue.matches("[1-9]+"))
		{
			test.pass("Successfully Validated");
		}
		else
		{
			String screenshotname="Quantity Change Validation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Validation failed");
			Assert.fail("Validation failed");
		}
	}
	
	
	
	
	@Test(priority=2)
	public void updatebuttonworking() throws IOException, InterruptedException
	{
		test=extent.createTest("Update Button Validation Test");
		crt = new cartpage(driver);
		crt.updatebtn();
		String currenturl=driver.getCurrentUrl();
		if(currenturl.equals("https://automationteststore.com/index.php?rt=checkout/cart"))
		{
			test.pass("Successfully Validated");
		}
		else
		{
			String screenshotname="Update Button Validation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Validation failed");
			Assert.fail("Validation failed");
		}
	}
	
	
	
	
	@Test(priority=4)
	public void quantityfieldlimitationcheck() throws IOException, InterruptedException
	{
		test=extent.createTest("Quantity Limit Validation Test");
		crt = new cartpage(driver);
		String actualvalue=crt.quantitycheck("35000");
		crt.updatebtn();
		if(actualvalue.matches("[1-9]+"))
		{
			test.pass("Successfully Validated");
		}
		else
		{
			String screenshotname="Quantity limit Validation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Validation failed");
			Assert.fail("Validation failed");
		}
	}
	
	
	
	
	@Test(priority=5)
	public void removebuttonworking() throws IOException, InterruptedException
	{
		test=extent.createTest("Remove Button Validation Test");
		crt = new cartpage(driver);
		int bef = crt.itemsincartremove().size();
		crt.removebtn1();
		Thread.sleep(3000);
		int aft = crt.itemsincartremove().size();
		if(aft == bef-1)
		{
			test.pass("Successfully Validated");
		}
		else
		{
			String screenshotname="Remove Button Validation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Validation failed");
			Assert.fail("Validation failed");
		}
	}
	
	
	
	
	@Test(priority=6)
	public void couponcodevalidation() throws IOException, InterruptedException
	{
		test=extent.createTest("Coupon Code Validation Test");
		crt = new cartpage(driver);
		WebElement x = crt.couponverify();
		if(x.isEnabled())
		{
			test.pass("Successfully Validated");
		}
		else
		{
			String screenshotname="Coupon Code Validation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Validation failed");
			Assert.fail("Validation failed");
		}
	}
	
	
	
	
	@Test(priority=7)
	public void zipcodevalidation() throws IOException, InterruptedException
	{
		test=extent.createTest("Zip Code Validation Test");
		crt = new cartpage(driver);
		WebElement x = crt.zipcodeverify();
		if(x.isEnabled())
		{
			test.pass("Successfully Validated");
		}
		else
		{
			String screenshotname="Zip Code Validation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Validation failed");
			Assert.fail("Validation failed");
		}
	}
	
	
	
	
	@Test(priority=8)
	public void continueshoppingnavigation() throws IOException, InterruptedException
	{
		test=extent.createTest("Continue Shopping Navigation Test");
		crt = new cartpage(driver);
		crt.continueshop();
		String currenturl=driver.getCurrentUrl();
		if(currenturl.equals("https://automationteststore.com/"))
		{
			test.pass("Successfully Navigated");
		}
		else
		{
			String screenshotname="Continue Shopping navigation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Navigation failed");
			Assert.fail("Navigation failed");
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
