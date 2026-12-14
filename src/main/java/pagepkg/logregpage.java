package pagepkg;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;


public class logregpage {

	
	WebDriver driver;
	
	
	@FindBy(xpath="//*[@id=\"loginFrm_loginname\"]")
	public WebElement user;
	
	@FindBy(xpath="//*[@id=\"loginFrm_password\"]")
	public WebElement pass;
	
	@FindBy(xpath="//*[@id=\"loginFrm\"]/fieldset/button")
	public WebElement login;
	
	@FindBy(xpath="//*[@id=\"loginFrm\"]/fieldset/a[1]")
	public WebElement frgtpass;
	
	@FindBy(xpath="//*[@id=\"loginFrm\"]/fieldset/a[2]")
	public WebElement frgtlog;
	
	@FindBy(xpath="//*[@id=\"accountFrm\"]/fieldset/button")
	public WebElement continuebtn;
	
	@FindBy(xpath="//*[@id=\"AccountFrm_firstname\"]")
	public WebElement fstnme;
	
	@FindBy(xpath="//*[@id=\"AccountFrm_lastname\"]")
	public WebElement lstnme;
	
	@FindBy(xpath="//*[@id=\"AccountFrm_email\"]")
	public WebElement mail;
	
	@FindBy(xpath="//*[@id=\"AccountFrm_address_1\"]")
	public WebElement addr;
	
	@FindBy(xpath="//*[@id=\"AccountFrm_city\"]")
	public WebElement cty;
	
	@FindBy(xpath="//*[@id=\"AccountFrm_postcode\"]")
	public WebElement zip;
	
	@FindBy(xpath="//*[@id=\"AccountFrm_country_id\"]")
	public WebElement cntry;
	
	@FindBy(xpath="//*[@id=\"AccountFrm_zone_id\"]")
	public WebElement state;
	
	@FindBy(xpath="//*[@id=\"AccountFrm_loginname\"]")
	public WebElement lognme;
	
	@FindBy(xpath="//*[@id=\"AccountFrm_password\"]")
	public WebElement psswd;
	
	@FindBy(xpath="//*[@id=\"AccountFrm_confirm\"]")
	public WebElement psswdcon;
	
	@FindBy(xpath="//*[@id=\"AccountFrm_newsletter0\"]")
	public WebElement sub;
	
	@FindBy(xpath="//*[@id=\"AccountFrm_agree\"]")
	public WebElement chkbx;
	
	@FindBy(xpath="//*[@id=\"AccountFrm\"]/div[5]/div/div/button")
	public WebElement con;
	
	@FindBy(xpath="//*[@id=\"main_menu_top\"]/li[2]/a/span")
	public WebElement acclogout;
	
	@FindBy(xpath="//*[@id=\"main_menu_top\"]/li[2]/ul/li[2]/a/span")
	public WebElement logout;
	
	
	
	
	

	
	
	
	
	public logregpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}








	public void loginvalues(String username,String password)
	{
		user.sendKeys(username);
		pass.sendKeys(password);
		login.click();
	}
	
	public void emptyvalidation()
	{
		login.click();
	}
	
	public void forgotpassword()
	{
		frgtpass.click();
	}
	
	public void forgotlogin()
	{
		frgtlog.click();
	}
	
	public void continuebutton()
	{
		continuebtn.click();
	}
	
	public void firstname(String name)
	{
		fstnme.sendKeys(name);
	}
	
	public void lastname(String name)
	{
		lstnme.sendKeys(name);
	}
	
	public void email(String email)
	{
		mail.sendKeys(email);
	}
	
	public void address(String address)
	{
		addr.sendKeys(address);
	}
	
	public void city(String place)
	{
		cty.sendKeys(place);
	}
	
	public void zipcode(String code)
	{
		zip.sendKeys(code);
	}
	
	public void countrydpdn() throws InterruptedException
	{
		Select sel = new Select(cntry);
		sel.selectByVisibleText("India");
		Thread.sleep(2000);
	}
	
	public void statedpdn()
	{
		Select sel1 = new Select(state);
		sel1.selectByVisibleText("Kerala");
	}
	
	public void loginname(String logname)
	{
		lognme.sendKeys(logname);
	}
	
	public void password(String passwordr)
	{
		psswd.sendKeys(passwordr);
	}
	
	public void confirmpassword(String passwordcr)
	{
		psswdcon.sendKeys(passwordcr);
	}
	
	public void subscribe()
	{
		sub.click();
	}
	
	public void checkbox()
	{
		chkbx.click();
	}
	
	public void continuebttn()
	{
		con.click();
	}
	
	public String firstnamefld(String name)
	{
		fstnme.sendKeys(name);
		String actualvalue=fstnme.getAttribute("value");
		return actualvalue;
	}
	
	public String lastnamefld(String name)
	{
		lstnme.sendKeys(name);
		String actualvalue=lstnme.getAttribute("value");
		return actualvalue;
	}
	
	public String emailfld(String email)
	{
		mail.sendKeys(email);
		String actualvalue=mail.getAttribute("value");
		return actualvalue;
	}
	
	public String addressfld(String name)
	{
		addr.sendKeys(name);
		String actualvalue=addr.getAttribute("value");
		return actualvalue;
	}
	
	public String cityfld(String name)
	{
		cty.sendKeys(name);
		String actualvalue=cty.getAttribute("value");
		return actualvalue;
	}
	
	public String zipcodefld(String code)
	{
		zip.sendKeys(code);
		String actualvalue=zip.getAttribute("value");
		return actualvalue;
	}
	
	public String loginnamefld(String name)
	{
		lognme.sendKeys(name);
		String actualvalue=lognme.getAttribute("value");
		return actualvalue;
	}
	
	public String passwordfld(String pass)
	{
		psswd.sendKeys(pass);
		String actualvalue=psswd.getAttribute("value");
		return actualvalue;
	}
	
	public String confirmpasswordfld(String pass)
	{
		psswdcon.sendKeys(pass);
		String actualvalue=psswdcon.getAttribute("value");
		return actualvalue;
	}
	
	public void logouting()
	{
		Actions act = new Actions(driver);
		act.moveToElement(acclogout);
		act.perform();
		logout.click();
	}
	
	
	
	

	
	
	
}
