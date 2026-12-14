package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class myaccountpage {

	
	WebDriver driver;
	
	
	@FindBy(xpath="//*[@id=\"maincontainer\"]/div/div[1]/div/ul/li[1]/a/i")
	public WebElement edit;
	
	@FindBy(xpath="//*[@id=\"maincontainer\"]/div/div[1]/div/ul/li[2]/a/i")
	public WebElement chngepss;
	
	@FindBy(xpath="//*[@id=\"maincontainer\"]/div/div[1]/div/ul/li[3]/a/i")
	public WebElement manaddbk;
	
	@FindBy(xpath="//*[@id=\"maincontainer\"]/div/div[1]/div/ul/li[4]/a/i")
	public WebElement wish;
	
	@FindBy(xpath="//*[@id=\"maincontainer\"]/div/div[1]/div/ul/li[5]/a/i")
	public WebElement ordhis;
	
	@FindBy(xpath="//*[@id=\"maincontainer\"]/div/div[1]/div/ul/li[6]/a/i")
	public WebElement transhis;
	
	@FindBy(xpath="//*[@id=\"maincontainer\"]/div/div[1]/div/ul/li[7]/a/i")
	public WebElement dnlds;
	
	@FindBy(xpath="//*[@id=\"maincontainer\"]/div/div[1]/div/ul/li[8]/a/i")
	public WebElement noti;
	
	@FindBy(xpath="//*[@id=\"maincontainer\"]/div/div[1]/div/ul/li[9]/a/i")
	public WebElement logoff;
	
	@FindBy(xpath="//*[@id=\"AccountFrm_firstname\"]")
	public WebElement accfnme;
	
	@FindBy(xpath="//*[@id=\"AccountFrm_lastname\"]")
	public WebElement acclnme;
	
	@FindBy(xpath="//*[@id=\"AccountFrm_email\"]")
	public WebElement accmail;
	
	@FindBy(xpath="//*[@id=\"AccountFrm\"]/div[2]/div/button")
	public WebElement acccon;
	
	@FindBy(xpath="//*[@id=\"PasswordFrm_current_password\"]")
	public WebElement currpass;
	
	@FindBy(xpath="//*[@id=\"PasswordFrm_password\"]")
	public WebElement newpass;
	
	@FindBy(xpath="//*[@id=\"PasswordFrm_confirm\"]")
	public WebElement confpass;
	
	@FindBy(xpath="//*[@id=\"PasswordFrm\"]/div[2]/div/a")
	public WebElement back;
	
	@FindBy(xpath="//*[@id=\"maincontainer\"]/div/div[1]/div/div/div[1]/table/tbody/tr/td[2]/button/i")
	public WebElement edit1;
	
	@FindBy(xpath="//*[@id=\"AddressFrm_address_1\"]")
	public WebElement add;
	
	@FindBy(xpath="//*[@id=\"AddressFrm\"]/div/fieldset/div[11]/div/a")
	public WebElement back1;
	
	@FindBy(xpath="//*[@id=\"maincontainer\"]/div/div[1]/div/div/div[2]/a[2]")
	public WebElement newadd;
	
	@FindBy(xpath="//*[@id=\"imFrm_settingsnewsletteremail\"]")
	public WebElement chkbox;
	
	
	
	
	
	
	
	
	
	public myaccountpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}



	





	public void editnavigation()
	{
		edit.click();
	}
	
	public void changepasswordnavigation()
	{
		chngepss.click();
	}
	
	public void manageaddressnavigation()
	{
		manaddbk.click();
	}
	
	public void wishlistnavigation()
	{
		wish.click();
	}
	
	public void orderhisnavigation()
	{
		ordhis.click();
	}
	
	public void transactionhisnavigation()
	{
		transhis.click();
	}
	
	public void downloadsnavigation()
	{
		dnlds.click();
	}
	
	public void notificationnavigation()
	{
		noti.click();
	}
	
	public void logoffnavigation()
	{
		logoff.click();
	}
	
	public WebElement accountfname()
	{
		return accfnme;
	}
	
	public WebElement accountlname()
	{
		return acclnme;
	}
	
	public WebElement accountmail()
	{
		return accmail;
	}
	
	public void accountcontinuebtn()
	{
		acccon.click();
	}
	
	public WebElement currentpass()
	{
		return currpass;
	}
	
	public WebElement newpass()
	{
		return newpass;
	}
	
	public WebElement confirmnewpass()
	{
		return confpass;
	}
	
	public void backbtn()
	{
		back.click();
	}
	
	public void editbtn()
	{
		edit1.click();
	}
	
	public WebElement addressvalidation()
	{
		return add;
	}
	
	public void back1btn()
	{
		back1.click();
	}
	
	public void newaddress()
	{
		newadd.click();
	}
	
	public void clickchkbx()
	{
		chkbox.click();
	}
	
	public WebElement chkboxvalidation()
	{
		return chkbox;
	}
	
	
	
	
	
	
	
	
	
	
	
	
}
