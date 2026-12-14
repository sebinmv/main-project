package testpkg;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.baseclass;
import basepkg.reporterclass;
import pagepkg.homepage;

public class hometest extends baseclass{
	
	homepage home;
	
	
	
	@Test(priority=1)
	public void titleverification() throws IOException
	{
		test=extent.createTest("Title Validation Test");
		String expected="A place to practice your automation skills!";
		String actual=driver.getTitle();
		System.out.println(actual);
		if(expected.equals(actual))
		{
			test.pass("Title verified");
		}
		else
		{
			String screenshotname="Title validation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Title verification failed");
			Assert.fail("Title verification failed");
		}
	}
	
	
	
	@Test(priority=2)
	public void logoverification() throws IOException
	{
		test=extent.createTest("Logo Validation Test");
		home = new homepage(driver);
		WebElement i = home.logoverify();
		if(i.isDisplayed())
		{
			System.out.println("Logo displayed");
			test.pass("Logo displayed");
		}
		else
		{
			String screenshotname="Logo validation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Logo not displayed");
			Assert.fail("Logo not displayed");
		}
	}
	
	
	
	
	@Test(priority=3)
	public void loginandregistrationnavigation() throws IOException
	{
		test=extent.createTest("Login/Register Navigation Test");
		home = new homepage(driver);
		home.logregnavigation();
		String currenturl=driver.getCurrentUrl();
		if(currenturl.equals("https://automationteststore.com/index.php?rt=account/login"))
		{
			test.pass("Successfully Navigated");
		}
		else
		{
			String screenshotname="Log/Reg navigation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Navigation failed");
			Assert.fail("Navigation failed");
		}
	}
	
	
	
	
	@Test(priority=4)
	public void specialsnavigation() throws IOException
	{
		test=extent.createTest("Specials Navigation Test");
		home = new homepage(driver);
		home.specialsnavigation();
		String currenturl=driver.getCurrentUrl();
		if(currenturl.equals("https://automationteststore.com/index.php?rt=product/special"))
		{
			test.pass("Successfully Navigated");
		}
		else
		{
			String screenshotname="Specials navigation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Navigation failed");
			Assert.fail("Navigation failed");
		}
	}
	
	
	
	
	@Test(priority=5)
	public void accountnavigation() throws IOException
	{
		test=extent.createTest("Account Navigation Test");
		home = new homepage(driver);
		home.accountnavigation();
		String currenturl=driver.getCurrentUrl();
		if(currenturl.equals("https://automationteststore.com/index.php?rt=account/login"))
		{
			test.pass("Successfully Navigated");
		}
		else
		{
			String screenshotname="Account navigation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Navigation failed");
			Assert.fail("Navigation failed");
		}
	}
	
	
	
	
	@Test(priority=6)
	public void cartnavigation() throws IOException
	{
		test=extent.createTest("Cart Navigation Test");
		home = new homepage(driver);
		home.cartnavigation();
		String currenturl=driver.getCurrentUrl();
		if(currenturl.equals("https://automationteststore.com/index.php?rt=checkout/cart"))
		{
			test.pass("Successfully Navigated");
		}
		else
		{
			String screenshotname="Cart navigation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Navigation failed");
			Assert.fail("Navigation failed");
		}
	}
	
	
	
	
	@Test(priority=7)
	public void checkoutnavigation() throws IOException
	{
		test=extent.createTest("Checkout Navigation Test");
		home = new homepage(driver);
		home.checkoutnavigation();
		String currenturl=driver.getCurrentUrl();
		if(currenturl.equals("https://automationteststore.com/index.php?rt=checkout/cart"))
		{
			test.pass("Successfully Navigated");
		}
		else
		{
			String screenshotname="Checkout navigation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Navigation failed");
			Assert.fail("Navigation failed");
		}
	}
	
	
	
	
	@Test(priority=8)
	public void searchfunctionbyvalue() throws IOException
	{
		test=extent.createTest("Search Functionality By Entering Value Validation Test");
		home = new homepage(driver);
		home.searchfnbyvalue("books");
		String currenturl=driver.getCurrentUrl();
		if(currenturl.equals("https://automationteststore.com/index.php?rt=product/category&path=65"))
		{
			test.pass("Search functionality passed");
		}
		else
		{
			String screenshotname="Search function";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Search functionality failed - No product found");
			Assert.fail("Search functionality failed");
		}
	}
	
	
	
	
	@Test(priority=9)
	public void searchfunctionfromdropdown() throws IOException
	{
		test=extent.createTest("Search Functionality From Dropdown Validation Test");
		home = new homepage(driver);
		home.searchfnbyselecting();
		String currenturl=driver.getCurrentUrl();
		if(currenturl.equals("https://automationteststore.com/index.php?rt=product/category&path=65"))
		{
			test.pass("Search functionality passed");
		}
		else
		{
			String screenshotname="Search function 1";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Search functionality failed - No product found");
			Assert.fail("Search functionality failed");
		}
	}
	
	
	
	
	@Test(priority=10)
	public void categorynavigation() throws IOException
	{
		test=extent.createTest("Category Navigation Test");
		home = new homepage(driver);
		home.categorynavigation();
		String currenturl=driver.getCurrentUrl();
		if(currenturl.equals("https://automationteststore.com/index.php?rt=product/category&path=58_60"))
		{
			test.pass("Successfully Navigated");
		}
		else
		{
			String screenshotname="Category navigation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Navigation failed");
			Assert.fail("Navigation failed");
		}
	}
	
	
	
	
	@Test(priority=12)
	public void addingproductstocart() throws IOException
	{
		driver.get(url);
		test=extent.createTest("Add To Cart Test");
		home = new homepage(driver);
		home.addtocart();
		String count = home.addtocartcount().getText();
		if(!count.equals("0"))
		{
			test.pass("Successfully added products to cart");
		}
		else
		{
			String screenshotname="Add to cart";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Add to cart failed");
			Assert.fail("Add to cart failed");
		}
	}
	
	
	
	
	@Test(priority=13)
	public void productnavigation() throws IOException
	{
		test=extent.createTest("Product Navigation Test");
		home = new homepage(driver);
		home.productnavigation();
		String currenturl=driver.getCurrentUrl();
		if(currenturl.equals("https://automationteststore.com/index.php?rt=product/product&product_id=50"))
		{
			test.pass("Successfully Navigated");
		}
		else
		{
			String screenshotname="Product navigation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Navigation failed");
			Assert.fail("Navigation failed");
		}
	}
	
	
	
	
	@Test(priority=11)
	public void currencychanging() throws IOException
	{
		test=extent.createTest("Currency Changing Test");
		home = new homepage(driver);
		home.currencychange();
		String currenturl=driver.getCurrentUrl();
		if(currenturl.equals("https://automationteststore.com/index.php?rt=product/category&path=58_60&currency=USD"))
		{
			test.pass("Successfully changed");
		}
		else
		{
			String screenshotname="Currency changing";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Changing failed");
			Assert.fail("Changing failed");
		}
	}
	
	
	
	
	@Test(priority=14)
	public void footerlinknavigation() throws IOException
	{
		test=extent.createTest("Footer Link Navigation Test");
		home = new homepage(driver);
		home.footerlink();
		String currenturl=driver.getCurrentUrl();
		if(currenturl.equals("https://automationteststore.com/index.php?rt=content/content&content_id=2"))
		{
			test.pass("Successfully Navigated");
		}
		else
		{
			String screenshotname="Footer navigation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Navigation failed");
			Assert.fail("Navigation failed");
		}
	}
	
	
	
	
	
	
	
	
	
	
	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
