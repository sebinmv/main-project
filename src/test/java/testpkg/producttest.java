package testpkg;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.baseclass;
import basepkg.reporterclass;
import pagepkg.homepage;
import pagepkg.logregpage;
import pagepkg.myaccountpage;
import pagepkg.productpage;

public class producttest extends baseclass {

	
	homepage home;
	logregpage lr;
	myaccountpage acc;
	productpage pro;
	
	
	
	
	@Test(priority=1)
	public void categorytshirtnavigation() throws IOException, InterruptedException
	{
		driver.get("https://automationteststore.com/");
		test=extent.createTest("Category T-shirt Navigation Test");
		pro = new productpage(driver);
		pro.tshirtnavigation();
		String currenturl=driver.getCurrentUrl();
		if(currenturl.equals("https://automationteststore.com/index.php?rt=product/category&path=68_70"))
		{
			test.pass("Successfully Navigated");
		}
		else
		{
			String screenshotname="Category T-shirt navigation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Navigation failed");
			Assert.fail("Navigation failed");
		}
	}
	
	
	
	
	@Test(priority=2)
	public void specificproductnavigation() throws IOException, InterruptedException
	{
		test=extent.createTest("Specific Product Navigation Test");
		pro = new productpage(driver);
		pro.specificproduct();
		String currenturl=driver.getCurrentUrl();
		if(currenturl.equals("https://automationteststore.com/index.php?rt=product/product&path=68_70&product_id=123"))
		{
			test.pass("Successfully Navigated");
		}
		else
		{
			String screenshotname="Specific Product navigation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Navigation failed");
			Assert.fail("Navigation failed");
		}
	}
	
	
	
	
	@Test(priority=3)
	public void productnamevalidation() throws IOException, InterruptedException
	{
		test=extent.createTest("Product Name Validation Test");
		pro = new productpage(driver);
		String dtl = pro.prodname().getText();
		if(dtl.equals("Casual 3/4 Sleeve Baseball T-Shirt"))
		{
			test.pass("Successfully Validated");
		}
		else
		{
			String screenshotname="Product Name Validation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Validation failed");
			Assert.fail("Validation failed");
		}
	}
	
	
	
	
	@Test(priority=4)
	public void productpricevalidation() throws IOException, InterruptedException
	{
		test=extent.createTest("Product Price Validation Test");
		pro = new productpage(driver);
		String dtl = pro.prodprice().getText();
		if(dtl.contains("$14.00"))
		{
			test.pass("Successfully Validated");
		}
		else
		{
			String screenshotname="Product Price Validation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Validation failed");
			Assert.fail("Validation failed");
		}
	}
	
	
	
	
	@Test(priority=5)
	public void productimagevalidation() throws IOException, InterruptedException
	{
		test=extent.createTest("Product Image Validation Test");
		pro = new productpage(driver);
		WebElement dtl = pro.prodimage();
		if(dtl.isDisplayed())
		{
			test.pass("Successfully Validated");
		}
		else
		{
			String screenshotname="Product Image Validation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Validation failed");
			Assert.fail("Validation failed");
		}
	}
	
	
	
	
	@Test(priority=6)
	public void productdescriptionvalidation() throws IOException, InterruptedException
	{
		test=extent.createTest("Product Description Validation Test");
		pro = new productpage(driver);
		String dtl = pro.proddescription().getText();
		if(dtl.contains("This classic raglan t-shirt is perfect for all occasions. Whether you are working out or hanging out"))
		{
			test.pass("Successfully Validated");
		}
		else
		{
			String screenshotname="Product Description Validation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Validation failed");
			Assert.fail("Validation failed");
		}
	}
	
	
	
	
	@Test(priority=7)
	public void productdescriptionandothertabsvalidation() throws IOException, InterruptedException
	{
		test=extent.createTest("Product Description And Other Tabs Validation Test");
		pro = new productpage(driver);
		try
		{
		pro.reviewclick();
		
		test.pass("Successfully Validated");
		}
		catch(Exception e)
		{
			String screenshotname="Product Description And Other Tabs Validation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Validation failed");
			Assert.fail("Validation failed");
		}
	}
	
	
	
	@Test(priority=8)
	public void sizeandcolorvalidation() throws IOException, InterruptedException
	{
		test=extent.createTest("Product Size And Color Validation Test");
		pro = new productpage(driver);
		pro.colorsize();
		if(pro.verclrsze().contains("Red"))
		{
			test.pass("Successfully Validated");
		}
		else
		{
			String screenshotname="Product Size And Color Validation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Validation failed");
			Assert.fail("Validation failed");
		}
	}
	
	
	
	
	@Test(priority=9)
	public void validdatainquantityfield() throws IOException, InterruptedException
	{
		test=extent.createTest("Valid Data In Quantity Validation Test");
		pro = new productpage(driver);
		String actualvalue=pro.quantity("4");
		if(actualvalue.matches("[0-9]+"))
		{
			test.pass("Successfully Validated");
		}
		else
		{
			String screenshotname="Valid Data In Quantity Validation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Validation failed");
			Assert.fail("Validation failed");
		}
	}
	
	
	
	
	@Test(priority=10)
	public void zeroinquantityfield() throws IOException, InterruptedException
	{
		driver.get("https://automationteststore.com/index.php?rt=product/product&path=68_70&product_id=123");
		test=extent.createTest("Zero In Quantity Validation Test");
		pro = new productpage(driver);
		String actualvalue=pro.quantity("0");
		if(actualvalue.matches("[1-9]+"))
		{
			test.pass("Successfully Validated");
		}
		else
		{
			String screenshotname="Zero In Quantity Validation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Validation failed");
			Assert.fail("Validation failed");
		}
	}
	
	
	
	
	@Test(priority=11)
	public void alphabetinquantityfield() throws IOException, InterruptedException
	{
		driver.get("https://automationteststore.com/index.php?rt=product/product&path=68_70&product_id=123");
		test=extent.createTest("Alphabet In Quantity Validation Test");
		pro = new productpage(driver);
		String actualvalue=pro.quantity("x");
		if(actualvalue.matches("[1-9]+"))
		{
			test.pass("Successfully Validated");
		}
		else
		{
			String screenshotname="Alphabet In Quantity Validation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Validation failed");
			Assert.fail("Validation failed");
		}
	}
	
	
	
	
	@Test(priority=12)
	public void specialcharacterinquantityfield() throws IOException, InterruptedException
	{
		driver.get("https://automationteststore.com/index.php?rt=product/product&path=68_70&product_id=123");
		test=extent.createTest("Special character In Quantity Validation Test");
		pro = new productpage(driver);
		String actualvalue=pro.quantity("$");
		if(actualvalue.matches("[1-9]+"))
		{
			test.pass("Successfully Validated");
		}
		else
		{
			String screenshotname="Special Character In Quantity Validation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Validation failed");
			Assert.fail("Validation failed");
		}
	}
	
	
	
	
	@Test(priority=13)
	public void productaddtocartclick() throws IOException, InterruptedException
	{
		test=extent.createTest("Add To Cart validation In Product Test");
		pro = new productpage(driver);
		pro.addtocart();
		String currenturl=driver.getCurrentUrl();
		if(currenturl.equals("https://automationteststore.com/index.php?rt=checkout/cart"))
		{
			test.pass("Successfully Added");
		}
		else
		{
			String screenshotname="Add To Cart validation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Failed In Adding");
			Assert.fail("Failed In Adding");
		}
	}
	
	
	
	
//	@Test(priority=14)
//	public void addtowishlistvalidation() throws IOException, InterruptedException
//	{
//		driver.get("https://automationteststore.com/index.php?rt=product/product&path=68_70&product_id=123");
//		test=extent.createTest("Add To Wishlist Validation Test");
//		pro = new productpage(driver);
//		pro.addtowishlist();
//		Thread.sleep(2000);
//		WebElement lst = pro.verifyaddtowish();
//		if(lst.isDisplayed())
//		{
//			test.pass("Successfully Validated");
//		}
//		else
//		{
//			String screenshotname="Add To Wishlist Validation";
//			reporterclass.screenshotMethod(driver, screenshotname);
//			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
//			test.fail("Validation failed");
//			Assert.fail("Validation failed");
//		}
//	}
	
	
	
	
	@Test(priority=14)
	public void outofstocktshirtnavigation() throws IOException, InterruptedException
	{
		driver.get("https://automationteststore.com/index.php?rt=product/category&path=68_70");
		test=extent.createTest("Out Of Stock T-shirt Navigation Test");
		pro = new productpage(driver);
		pro.outofstocknavigation();
		String currenturl=driver.getCurrentUrl();
		if(currenturl.equals("https://automationteststore.com/index.php?rt=product/product&path=68_70&product_id=122"))
		{
			test.pass("Successfully Navigated");
		}
		else
		{
			String screenshotname="Out Of Stock T-shirt navigation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Navigation failed");
			Assert.fail("Navigation failed");
		}
		Thread.sleep(2000);
	}
	
	
	
	
//	@Test(priority=15)
//	public void outofstockfieldvalidation() throws IOException, InterruptedException
//	{
//		test=extent.createTest("Out Of Stock Button Validation Test");
//		pro = new productpage(driver);
//		WebElement btn = pro.outofstockbtn();
//		if(btn.isEnabled())
//		{
//			test.pass("Successfully Validated");
//		}
//		else
//		{
//			String screenshotname="Out Of Stock Button Validation";
//			reporterclass.screenshotMethod(driver, screenshotname);
//			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
//			test.fail("Validation failed");
//			Assert.fail("Validation failed");
//		}
//	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
