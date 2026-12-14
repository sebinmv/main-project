package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class productpage {

	
	WebDriver driver;
	
	
	
	@FindBy(xpath="//*[@id=\"categorymenu\"]/nav/ul/li[2]/a")
	public WebElement aaa;
	
	@FindBy(xpath="//*[@id=\"categorymenu\"]/nav/ul/li[2]/div/ul[1]/li[2]/a")
	public WebElement ctshirt;
	
	@FindBy(xpath="//*[@id=\"maincontainer\"]/div/div/div/div/div[3]/div[3]/div[2]/a/img")
	public WebElement spepro;
	
	@FindBy(xpath="//*[@id=\"product_details\"]/div/div[2]/div/div/h1/span")
	public WebElement pronme;
	
	@FindBy(xpath="//*[@id=\"product_details\"]/div/div[2]/div/div/div[1]/div/div")
	public WebElement proprice;
	
	@FindBy(xpath="//*[@id=\"product_details\"]/div/div[1]/div[1]/a/img")
	public WebElement proimg;
	
	@FindBy(xpath="//*[@id=\"description\"]")
	public WebElement prodes;
	
	@FindBy(xpath="//*[@id=\"myTab\"]/li[2]/a")
	public WebElement daot;
	
	@FindBy(xpath="//*[@id=\"option353\"]")
	public WebElement clrsze;
	
	@FindBy(xpath="//*[@id=\"product_quantity\"]")
	public WebElement qnty;
	
	@FindBy(xpath="//*[@id=\"product\"]/fieldset/div[6]/ul/li/a")
	public WebElement atcc;
	
	@FindBy(xpath="//*[@id=\"product\"]/fieldset/div[7]")
	public WebElement addwish;
	
	@FindBy(xpath="//*[@id=\"product\"]/fieldset/div[6]")
	public WebElement rmvewish;
	
	@FindBy(xpath="//*[@id=\"maincontainer\"]/div/div/div/div/div[3]/div[1]/div[2]/a/img")
	public WebElement outimg;
	
	@FindBy(xpath="//*[@id=\"product\"]/fieldset/div[5]/ul/li/span")
	public WebElement oos;
	
	
	
	
	
	
	
	
	public productpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}








	public void tshirtnavigation() 
	{
		Actions act = new Actions(driver);
		act.moveToElement(aaa);
		act.perform();
		ctshirt.click();
	}
	
	public void specificproduct()
	{
		spepro.click();
	}
	
	public WebElement prodname()
	{
		return pronme;
	}
	
	public WebElement prodprice()
	{
		return proprice;
	}
	
	public WebElement prodimage()
	{
		return proimg;
	}
	
	public WebElement proddescription()
	{
		return prodes;
	}
	
	public void reviewclick()
	{
		daot.click();
	}
	
	public void colorsize()
	{
		Select sel = new Select(clrsze);
		sel.selectByIndex(1);
	}
	
	public String verclrsze()
	{
		Select sel1 = new Select(clrsze);
		return sel1.getFirstSelectedOption().getText();
	}
	
	public String quantity(String value)
	{
		qnty.clear();
		qnty.sendKeys(value);
		String actualvalue=qnty.getAttribute("value");
		return actualvalue;
	}
	
	public void addtocart()
	{
		atcc.click();
	}
	
	public void addtowishlist()
	{
		addwish.click();
	}
	
	public WebElement verifyaddtowish()
	{
		return rmvewish;
	}
	
	public void removefromwishlist()
	{
		rmvewish.click();
	}
		
	public WebElement verifyremovefromwish()
	{
		return addwish;
	}
	
	public void outofstocknavigation()
	{
		outimg.click();
	}
	
	public WebElement outofstockbtn()
	{
		return oos;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
