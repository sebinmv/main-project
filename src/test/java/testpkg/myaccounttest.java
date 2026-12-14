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

public class myaccounttest extends baseclass{

	
	homepage home;
	logregpage lr;
	myaccountpage acc;
	
	
	
	
	
	@Test(priority=1)
	public void editaccountdetailsnavigation() throws IOException, InterruptedException
	{
		driver.get("https://automationteststore.com/index.php?rt=account/account");
		test=extent.createTest("Editing Navigation Test");
		acc = new myaccountpage(driver);
		acc.editnavigation();
		String currenturl=driver.getCurrentUrl();
		if(currenturl.equals("https://automationteststore.com/index.php?rt=account/edit"))
		{
			test.pass("Successfully Navigated");
		}
		else
		{
			String screenshotname="Edit navigation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Navigation failed");
			Assert.fail("Navigation failed");
		}
	}
	
	
	
	
	@Test(priority=2)
	public void firstnamefieldvalidation() throws IOException, InterruptedException
	{
		test=extent.createTest("Firstname Field Validation Test");
		acc = new myaccountpage(driver);
		WebElement fld=acc.accountfname();
		if(fld.isEnabled())
		{
			test.pass("Field is enabled");
		}
		else
		{
			String screenshotname="Firstname Field Validation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Field is not enabled");
			Assert.fail("Field is not enabled");
		}
	}
	
	
	
	
	@Test(priority=3)
	public void lastnamefieldvalidation() throws IOException, InterruptedException
	{
		test=extent.createTest("Lastname Field Validation Test");
		acc = new myaccountpage(driver);
		WebElement fld=acc.accountlname();
		if(fld.isEnabled())
		{
			test.pass("Field is enabled");
		}
		else
		{
			String screenshotname="Lastname Field Validation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Field is not enabled");
			Assert.fail("Field is not enabled");
		}
	}
	
	
	
	
	@Test(priority=4)
	public void emailfieldvalidation() throws IOException, InterruptedException
	{
		test=extent.createTest("Email Field Validation Test");
		acc = new myaccountpage(driver);
		WebElement fld=acc.accountmail();
		if(fld.isEnabled())
		{
			test.pass("Field is enabled");
		}
		else
		{
			String screenshotname="Email Field Validation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Field is not enabled");
			Assert.fail("Field is not enabled");
		}
		acc.accountcontinuebtn();
	}
	
	
	
	
	@Test(priority=5)
	public void changepasswordnavigation() throws IOException, InterruptedException
	{
		driver.get("https://automationteststore.com/index.php?rt=account/account");
		test=extent.createTest("Change Password Navigation Test");
		acc = new myaccountpage(driver);
		acc.changepasswordnavigation();
		String currenturl=driver.getCurrentUrl();
		if(currenturl.equals("https://automationteststore.com/index.php?rt=account/password"))
		{
			test.pass("Successfully Navigated");
		}
		else
		{
			String screenshotname="Password change navigation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Navigation failed");
			Assert.fail("Navigation failed");
		}
	}
	
	
	
	
	@Test(priority=6)
	public void currentpasswordfieldvalidation() throws IOException, InterruptedException
	{
		test=extent.createTest("Current Password Field Validation Test");
		acc = new myaccountpage(driver);
		WebElement fld=acc.currentpass();
		if(fld.isEnabled())
		{
			test.pass("Field is enabled");
		}
		else
		{
			String screenshotname="Current Password Field Validation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Field is not enabled");
			Assert.fail("Field is not enabled");
		}
	}
	
	
	
	
	@Test(priority=7)
	public void newpasswordfieldvalidation() throws IOException, InterruptedException
	{
		test=extent.createTest("New Password Field Validation Test");
		acc = new myaccountpage(driver);
		WebElement fld=acc.newpass();
		if(fld.isEnabled())
		{
			test.pass("Field is enabled");
		}
		else
		{
			String screenshotname="New Password Field Validation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Field is not enabled");
			Assert.fail("Field is not enabled");
		}
	}
	
	
	
	
	@Test(priority=8)
	public void confirmnewpasswordfieldvalidation() throws IOException, InterruptedException
	{
		test=extent.createTest("Confirm New Password Field Validation Test");
		acc = new myaccountpage(driver);
		WebElement fld=acc.confirmnewpass();
		if(fld.isEnabled())
		{
			test.pass("Field is enabled");
		}
		else
		{
			String screenshotname="Confirm New Password Field Validation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Field is not enabled");
			Assert.fail("Field is not enabled");
		}
		acc.backbtn();
	}
	
	
	
	
	@Test(priority=9)
	public void manageaddressbooknavigation() throws IOException, InterruptedException
	{
		driver.get("https://automationteststore.com/index.php?rt=account/account");
		test=extent.createTest("Manage Address Navigation Test");
		acc = new myaccountpage(driver);
		acc.manageaddressnavigation();
		String currenturl=driver.getCurrentUrl();
		if(currenturl.equals("https://automationteststore.com/index.php?rt=account/address"))
		{
			test.pass("Successfully Navigated");
		}
		else
		{
			String screenshotname="Manage Address navigation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Navigation failed");
			Assert.fail("Navigation failed");
		}
	}
	
	
	
	
	@Test(priority=10)
	public void addressfieldvalidation() throws IOException, InterruptedException
	{
		test=extent.createTest("Address Field Validation Test");
		acc = new myaccountpage(driver);
		acc.editbtn();
		WebElement fld=acc.addressvalidation();
		if(fld.isEnabled())
		{
			test.pass("Field is enabled");
		}
		else
		{
			String screenshotname="Address Field Validation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Field is not enabled");
			Assert.fail("Field is not enabled");
		}
		acc.back1btn();
	}
	
	
	
	
	@Test(priority=11)
	public void newaddressnavigation() throws IOException, InterruptedException
	{
		test=extent.createTest("New Address Navigation Test");
		acc = new myaccountpage(driver);
		acc.newaddress();
		String currenturl=driver.getCurrentUrl();
		if(currenturl.equals("https://automationteststore.com/index.php?rt=account/address/insert"))
		{
			test.pass("Successfully Navigated");
		}
		else
		{
			String screenshotname="New Address navigation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Navigation failed");
			Assert.fail("Navigation failed");
		}
	}
	
	
	
	
	@Test(priority=12)
	public void wishlistnavigation() throws IOException, InterruptedException
	{
		driver.get("https://automationteststore.com/index.php?rt=account/account");
		test=extent.createTest("Wishlist Navigation Test");
		acc = new myaccountpage(driver);
		acc.wishlistnavigation();
		String currenturl=driver.getCurrentUrl();
		if(currenturl.equals("https://automationteststore.com/index.php?rt=account/wishlist"))
		{
			test.pass("Successfully Navigated");
		}
		else
		{
			String screenshotname="Wishlist navigation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Navigation failed");
			Assert.fail("Navigation failed");
		}
	}
	
	
	
	
	@Test(priority=13)
	public void orderhistorynavigation() throws IOException, InterruptedException
	{
		driver.get("https://automationteststore.com/index.php?rt=account/account");
		test=extent.createTest("Order History Navigation Test");
		acc = new myaccountpage(driver);
		acc.orderhisnavigation();
		String currenturl=driver.getCurrentUrl();
		if(currenturl.equals("https://automationteststore.com/index.php?rt=account/history"))
		{
			test.pass("Successfully Navigated");
		}
		else
		{
			String screenshotname="Order History navigation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Navigation failed");
			Assert.fail("Navigation failed");
		}
	}
	
	
	
	
	@Test(priority=14)
	public void transactionhistorynavigation() throws IOException, InterruptedException
	{
		driver.get("https://automationteststore.com/index.php?rt=account/account");
		test=extent.createTest("Transaction History Navigation Test");
		acc = new myaccountpage(driver);
		acc.transactionhisnavigation();
		String currenturl=driver.getCurrentUrl();
		if(currenturl.equals("https://automationteststore.com/index.php?rt=account/transactions"))
		{
			test.pass("Successfully Navigated");
		}
		else
		{
			String screenshotname="Transaction History navigation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Navigation failed");
			Assert.fail("Navigation failed");
		}
	}
	
	
	
	
	@Test(priority=15)
	public void downloadsnavigation() throws IOException, InterruptedException
	{
		driver.get("https://automationteststore.com/index.php?rt=account/account");
		test=extent.createTest("Downloads Navigation Test");
		acc = new myaccountpage(driver);
		acc.downloadsnavigation();
		String currenturl=driver.getCurrentUrl();
		if(currenturl.equals("https://automationteststore.com/index.php?rt=account/download"))
		{
			test.pass("Successfully Navigated");
		}
		else
		{
			String screenshotname="Downloads navigation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Navigation failed");
			Assert.fail("Navigation failed");
		}
	}
	
	
	
	
	@Test(priority=16)
	public void notificationnavigation() throws IOException, InterruptedException
	{
		driver.get("https://automationteststore.com/index.php?rt=account/account");
		test=extent.createTest("Notification Navigation Test");
		acc = new myaccountpage(driver);
		acc.notificationnavigation();
		String currenturl=driver.getCurrentUrl();
		if(currenturl.equals("https://automationteststore.com/index.php?rt=account/notification"))
		{
			test.pass("Successfully Navigated");
		}
		else
		{
			String screenshotname="Notification navigation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Navigation failed");
			Assert.fail("Navigation failed");
		}
	}
	
	
	
	
	@Test(priority=17)
	public void checkboxclickandvalidation() throws IOException, InterruptedException
	{
		test=extent.createTest("Checkbox Validation Test");
		acc = new myaccountpage(driver);
		acc.clickchkbx();
		WebElement fld=acc.chkboxvalidation();
		if(fld.isSelected())
		{
			test.pass("Checkbox is selected");
		}
		else
		{
			String screenshotname="Checkbox Validation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Checkbox is not selected");
			Assert.fail("Checkbox is not selected");
		}
	}
	
	
	
	
	@Test(priority=18)
	public void logoutnavigation() throws IOException, InterruptedException
	{
		driver.get("https://automationteststore.com/index.php?rt=account/account");
		test=extent.createTest("Logout Navigation Test");
		acc = new myaccountpage(driver);
		acc.logoffnavigation();
		String currenturl=driver.getCurrentUrl();
		if(currenturl.equals("https://automationteststore.com/index.php?rt=account/logout"))
		{
			test.pass("Successfully Navigated");
		}
		else
		{
			String screenshotname="Logout navigation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Navigation failed");
			Assert.fail("Navigation failed");
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
