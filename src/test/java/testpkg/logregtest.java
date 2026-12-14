package testpkg;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import basepkg.baseclass;
import basepkg.reporterclass;
import pagepkg.homepage;
import pagepkg.logregpage;
import utilitypkg.excelutility;

public class logregtest extends baseclass{

	
	homepage home;
	logregpage lr;
	
	
	
	@DataProvider(name="loginData")
	public Object[][] getData() throws IOException
	{
		String path="C:\\Users\\SEBIN V\\Downloads\\Untitled spreadsheet (1).xlsx";
		return excelutility.getTestData(path, "Sheet1");
	}
	
	
	@Test(dataProvider = "loginData",priority=4)
	public void loginverification(String username,String password) throws IOException
	{
		driver.get("https://automationteststore.com/index.php?rt=account/login");
		test=extent.createTest("Login Test-"+username);
		lr = new logregpage(driver);
		lr.loginvalues(username, password);
		System.out.println("executed for:" +username);
		String currentUrl=driver.getCurrentUrl();
		System.out.println(currentUrl);
		if(currentUrl.equals("https://automationteststore.com/index.php?rt=account/account"))
		{
			test.pass("Login successful for:" +username);
		}
		else
		{
			String screenshotname="Login failed" +username;
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse-workspace\\swaglabsminimvn\\reports\\" + screenshotname + ".png");
			test.fail("Login failed for" +username);
			Assert.fail("Login failed for" +username);
		}
		lr.logouting();
	}
	
	
	
	
	@Test(priority=1)
	public void emptyfieldvalidation() throws IOException
	{
		driver.get("https://automationteststore.com/index.php?rt=account/login");
		test=extent.createTest("Empty Field Validation Test");
		lr = new logregpage(driver);
		lr.emptyvalidation();
		String currentUrl=driver.getCurrentUrl();
		if(currentUrl.equals("https://automationteststore.com/index.php?rt=account/account"))
		{
			String screenshotname="Logo validation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Logo not displayed");
			Assert.fail("Logo not displayed");
		}
		else
		{
			test.pass("Logo displayed");
		}
	}
	
	
	
	
	@Test(priority=2)
	public void forgotpasswordnavigation() throws IOException
	{
		driver.get("https://automationteststore.com/index.php?rt=account/login");
		test=extent.createTest("Forgot Password Navigation Test");
		lr = new logregpage(driver);
		lr.forgotpassword();
		String currenturl=driver.getCurrentUrl();
		if(currenturl.equals("https://automationteststore.com/index.php?rt=account/forgotten/password"))
		{
			test.pass("Successfully Navigated");
		}
		else
		{
			String screenshotname="Forgot Password navigation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Navigation failed");
			Assert.fail("Navigation failed");
		}
	}
	
	
	
	
	@Test(priority=3)
	public void forgotloginnavigation() throws IOException
	{
		driver.get("https://automationteststore.com/index.php?rt=account/login");
		test=extent.createTest("Forgot Login Navigation Test");
		lr = new logregpage(driver);
		lr.forgotlogin();
		String currenturl=driver.getCurrentUrl();
		if(currenturl.equals("https://automationteststore.com/index.php?rt=account/forgotten/loginname"))
		{
			test.pass("Successfully Navigated");
		}
		else
		{
			String screenshotname="Forgot Login navigation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Navigation failed");
			Assert.fail("Navigation failed");
		}
	}
	
	
	
	
	@Test(priority=5)
	public void continuebuttonnavigation() throws IOException
	{
		driver.get("https://automationteststore.com/index.php?rt=account/login");
		test=extent.createTest("Continue Button Navigation Test");
		lr = new logregpage(driver);
		lr.continuebutton();
		String currenturl=driver.getCurrentUrl();
		if(currenturl.equals("https://automationteststore.com/index.php?rt=account/create"))
		{
			test.pass("Successfully Navigated");
		}
		else
		{
			String screenshotname="Continue Button navigation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Navigation failed");
			Assert.fail("Navigation failed");
		}
	}
	
	
	
	
	@Test(priority=21)
	public void newaccountcreation() throws IOException, InterruptedException
	{
		driver.get("https://automationteststore.com/index.php?rt=account/create");
		test=extent.createTest("New Account Creation Test");
		long timestamp = System.currentTimeMillis();
		String Email="veltri"+timestamp+"@gmail.com";
		String Loginname="veltrimax"+timestamp;
		
		lr = new logregpage(driver);
		lr.firstname("max");
		lr.lastname("veltri");
		lr.email(Email);
		lr.address("veltrihouse");
		lr.city("trivandrum");
		lr.zipcode("122134");
		lr.countrydpdn();
		lr.statedpdn();
		lr.loginname(Loginname);
		lr.password("v12312");
		lr.confirmpassword("v12312");
		lr.subscribe();
		lr.checkbox();
		lr.continuebttn();
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
		wait.until(ExpectedConditions.urlContains("account/success"));
		String currenturl=driver.getCurrentUrl();
		if(currenturl.equals("https://automationteststore.com/index.php?rt=account/success"))
		{
			test.pass("Successfully Created");
		}
		else
		{
			String screenshotname="New account creation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Account creation failed");
			Assert.fail("Account creation failed");
		}
	}
	
	
	
	
	@Test(priority=6)
	public void numbersinfirstnamefield() throws IOException, InterruptedException
	{
		driver.get("https://automationteststore.com/index.php?rt=account/create");
		test=extent.createTest("Numbers In First Name Test");
		lr = new logregpage(driver);
		String actualvalue=lr.firstnamefld("1234");
		if(actualvalue.matches("[a-zA-Z]+"))
		{
			test.pass("Do not accepts numbers only");
		}
		else
		{
			String screenshotname="Numbers in first name";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Accept Numbers only");
			Assert.fail("Accept Numbers only");
		}
	}
	
	
	
	
	@Test(priority=7)
	public void specialcharactersinfirstnamefield() throws IOException, InterruptedException
	{
		driver.get("https://automationteststore.com/index.php?rt=account/create");
		test=extent.createTest("Special Characters In First Name Test");
		lr = new logregpage(driver);
		String actualvalue=lr.firstnamefld("@#$%");
		if(actualvalue.matches("[a-zA-Z]+"))
		{
			test.pass("Do not accepts Special Characters only");
		}
		else
		{
			String screenshotname="Special characters in first name";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Accepts Special Characters only");
			Assert.fail("Accepts Special Characters only");
		}
	}
	
	
	
	
	@Test(priority=8)
	public void numbersinlastnamefield() throws IOException, InterruptedException
	{
		driver.get("https://automationteststore.com/index.php?rt=account/create");
		test=extent.createTest("Numbers In Last Name Test");
		lr = new logregpage(driver);
		String actualvalue=lr.lastnamefld("1234");
		if(actualvalue.matches("[a-zA-Z]+"))
		{
			test.pass("Do not accepts numbers only");
		}
		else
		{
			String screenshotname="Numbers in last name";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Accepts Numbers only");
			Assert.fail("Accepts Numbers only");
		}
	}
	
	
	
	
	@Test(priority=9)
	public void specialcharactersinlastnamefield() throws IOException, InterruptedException
	{
		driver.get("https://automationteststore.com/index.php?rt=account/create");
		test=extent.createTest("Special Characters In Last Name Test");
		lr = new logregpage(driver);
		String actualvalue=lr.lastnamefld("@#$%");
		if(actualvalue.matches("[a-zA-Z]+"))
		{
			test.pass("Do not accepts Special Characters only");
		}
		else
		{
			String screenshotname="Special characters in last name";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Accepts Special Characters only");
			Assert.fail("Accepts Special Characters only");
		}
	}
	
	
	
	
	@Test(priority=10)
	public void emailvalidation() throws IOException, InterruptedException
	{
		driver.get("https://automationteststore.com/index.php?rt=account/create");
		test=extent.createTest("Email Validation Test");
		lr = new logregpage(driver);
		String actualvalue=lr.emailfld("sevi122gmail.com");
		if(actualvalue.contains("@"))
		{
			String screenshotname="Email Validation";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Accepts without @");
			Assert.fail("Accepts without @");
		}
		else
		{
			test.pass("Does not accepts without @");
		}
	}
	
	
	
	
	@Test(priority=11)
	public void numbersinaddressfield() throws IOException, InterruptedException
	{
		driver.get("https://automationteststore.com/index.php?rt=account/create");
		test=extent.createTest("Numbers In Address Test");
		lr = new logregpage(driver);
		String actualvalue=lr.addressfld("1234");
		if(actualvalue.matches("[a-zA-Z]+"))
		{
			test.pass("Do not accepts numbers only");
		}
		else
		{
			String screenshotname="Numbers in address";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Accepts Numbers only");
			Assert.fail("Accepts Numbers only");
		}
	}
	
	
	
	
	@Test(priority=12)
	public void specialcharactersinaddressfield() throws IOException, InterruptedException
	{
		driver.get("https://automationteststore.com/index.php?rt=account/create");
		test=extent.createTest("Special Characters In Address Test");
		lr = new logregpage(driver);
		String actualvalue=lr.addressfld("@#$%");
		if(actualvalue.matches("[a-zA-Z]+"))
		{
			test.pass("Do not accepts Special Characters only");
		}
		else
		{
			String screenshotname="Special characters in address";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Accepts Special Characters only");
			Assert.fail("Accepts Special Characters only");
		}
	}
	
	
	
	
	@Test(priority=13)
	public void numbersincityfield() throws IOException, InterruptedException
	{
		driver.get("https://automationteststore.com/index.php?rt=account/create");
		test=extent.createTest("Numbers In City Test");
		lr = new logregpage(driver);
		String actualvalue=lr.cityfld("1234");
		if(actualvalue.matches("[a-zA-Z]+"))
		{
			test.pass("Do not accepts numbers only");
		}
		else
		{
			String screenshotname="Numbers in city";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Accepts Numbers only");
			Assert.fail("Accepts Numbers only");
		}
	}
	
	
	
	
	@Test(priority=14)
	public void specialcharactersincityfield() throws IOException, InterruptedException
	{
		driver.get("https://automationteststore.com/index.php?rt=account/create");
		test=extent.createTest("Special Characters In City Test");
		lr = new logregpage(driver);
		String actualvalue=lr.cityfld("@#$%");
		if(actualvalue.matches("[a-zA-Z]+"))
		{
			test.pass("Do not accepts Special Characters only");
		}
		else
		{
			String screenshotname="Special characters in city";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Accepts Special Characters only");
			Assert.fail("Accepts Special Characters only");
		}
	}
	
	
	
	
	@Test(priority=15)
	public void alphabetsinzipcodefield() throws IOException, InterruptedException
	{
		driver.get("https://automationteststore.com/index.php?rt=account/create");
		test=extent.createTest("Alphabets In Zipcode Test");
		lr = new logregpage(driver);
		String actualvalue=lr.zipcodefld("asdfg");
		if(actualvalue.matches("[0-9]+"))
		{
			test.pass("Do not accepts Alphabets only");
		}
		else
		{
			String screenshotname="Alphabets in zipcode";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Accepts Alphabets only");
			Assert.fail("Accepts Alphabets only");
		}
	}
	
	
	
	
	@Test(priority=16)
	public void specialcharactersinzipcodefield() throws IOException, InterruptedException
	{
		driver.get("https://automationteststore.com/index.php?rt=account/create");
		test=extent.createTest("Special Characters In Zipcode Test");
		lr = new logregpage(driver);
		String actualvalue=lr.zipcodefld("@#$%");
		if(actualvalue.matches("[0-9]+"))
		{
			test.pass("Do not accepts Special Characters only");
		}
		else
		{
			String screenshotname="Special characters in zipcode";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Accepts Special Characters only");
			Assert.fail("Accepts Special Characters only");
		}
	}
	
	
	
	
	@Test(priority=17)
	public void numbersinloginnamefield() throws IOException, InterruptedException
	{
		driver.get("https://automationteststore.com/index.php?rt=account/create");
		test=extent.createTest("Numbers In Loginname Test");
		lr = new logregpage(driver);
		String actualvalue=lr.loginnamefld("1234");
		if(actualvalue.matches("[a-zA-Z]+"))
		{
			test.pass("Do not accepts numbers only");
		}
		else
		{
			String screenshotname="Numbers in Loginname";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Accepts Numbers only");
			Assert.fail("Accepts Numbers only");
		}
	}
	
	
	
	
	@Test(priority=18)
	public void specialcharactersinloginnamefield() throws IOException, InterruptedException
	{
		driver.get("https://automationteststore.com/index.php?rt=account/create");
		test=extent.createTest("Special Characters In Loginname Test");
		lr = new logregpage(driver);
		String actualvalue=lr.loginnamefld("@#$%");
		if(actualvalue.matches("[a-zA-Z]+"))
		{
			test.pass("Do not accepts Special Characters only");
		}
		else
		{
			String screenshotname="Special characters in Loginname";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Accepts Special Characters only");
			Assert.fail("Accepts Special Characters only");
		}
	}
	
	
	
	
	@Test(priority=19)
	public void checkpasswordstrength() throws IOException, InterruptedException
	{
		driver.get("https://automationteststore.com/index.php?rt=account/create");
		test=extent.createTest("Password Strength Test");
		lr = new logregpage(driver);
		String actualvalue=lr.passwordfld("22113456");
		if(actualvalue.matches("(?=.*[a-zA-Z])(?=.*[0-9])(?=.*[@#$%^&+=!]).{8,}"))
		{
			test.pass("Password is secure");
		}
		else
		{
			String screenshotname="Password Strength";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Password accepts weak password");
			Assert.fail("Password accepts weak password");
		}
	}
	
	
	
	
	@Test(priority=20)
	public void checkconfirmpasswordstrength() throws IOException, InterruptedException
	{
		driver.get("https://automationteststore.com/index.php?rt=account/create");
		test=extent.createTest("Confirm Password Strength Test");
		lr = new logregpage(driver);
		String actualvalue=lr.confirmpasswordfld("sevioooo");
		if(actualvalue.matches("(?=.*[a-zA-Z])(?=.*[0-9])(?=.*[@#$%^&+=!]).{8,}"))
		{
			test.pass("Confirm Password is secure");
		}
		else
		{
			String screenshotname="Confirm Password Strength";
			reporterclass.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\SEBIN V\\eclipse\\java-2026-09\\eclipse\\Mainprojectmvn\\reports\\" + screenshotname + ".png");
			test.fail("Confirm Password accepts weak password");
			Assert.fail("Confirm Password accepts weak password");
		}
	}
	
	
	
	
	
	
	
	
	
	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
