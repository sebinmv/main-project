package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class homepage {
	
	
	WebDriver driver;
	
	
    	
	@FindBy(xpath="/html/body/div/header/div[1]/div/div[1]/a/img")
	public WebElement logo;
	
	@FindBy(xpath="//*[@id=\"customer_menu_top\"]/li/a")
	public WebElement logreg;
	
	@FindBy(xpath="//*[@id=\"main_menu_top\"]/li[1]/a/span")
	public WebElement spcls;
	
	@FindBy(xpath="//*[@id=\"main_menu_top\"]/li[2]/a/span")
	public WebElement acc;
	
	@FindBy(xpath="//*[@id=\"main_menu_top\"]/li[3]/a/span")
	public WebElement cart;
	
	@FindBy(xpath="//*[@id=\"main_menu_top\"]/li[4]/a/span")
	public WebElement chkout;
	
	@FindBy(xpath="//*[@id=\"filter_keyword\"]")
	public WebElement srchfld;
	
	@FindBy(xpath="//*[@id=\"search_form\"]/div/div")
	public WebElement srchicn;
	
	@FindBy(xpath="//*[@id=\"category_65\"]")
	public WebElement books;
	
	@FindBy(xpath="//*[@id=\"categorymenu\"]/nav/ul/li[6]/a")
	public WebElement men;
	
	@FindBy(xpath="//*[@id=\"categorymenu\"]/nav/ul/li[6]/div/ul[1]/li[4]/a")
	public WebElement skncre;
	
	@FindBy(xpath="//*[@id=\"block_frame_featured_1769\"]/div/div[1]/div[2]/div[3]/a")
	public WebElement prdt1;
	
	@FindBy(xpath="//*[@id=\"block_frame_featured_1769\"]/div/div[2]/div[2]/div[3]/a")
	public WebElement prdt2;
	
	@FindBy(xpath="/html/body/div/header/div[2]/div/div[3]/ul/li/a")
	public WebElement crtfld;
	
	@FindBy(xpath="//*[@id=\"block_frame_featured_1769\"]/div/div[1]/div[1]/div/a")
	public WebElement product;
	
	@FindBy(xpath="/html/body/div/header/div[2]/div/div[2]/ul/li/a")
	public WebElement currency;
	
	@FindBy(xpath="/html/body/div/header/div[2]/div/div[2]/ul/li/ul/li[3]/a")
	public WebElement usd;
	
	@FindBy(xpath="//*[@id=\"footer\"]/footer/section[2]/div/div[1]/div/ul/li[2]/div/a")
	public WebElement footer;
	
	
	
	
	
	
	
  	
	
	public homepage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}

	
	
	
	

	public WebElement logoverify()
	{
		return logo;
	}
	
	public void logregnavigation()
	{
		logreg.click();
	}
	
	public void specialsnavigation()
	{
		spcls.click();
	}
	
	public void accountnavigation()
	{
		acc.click();
	}
	
	public void cartnavigation()
	{
		cart.click();
	}
	
	public void checkoutnavigation()
	{
		chkout.click();
	}
	
	public void searchfnbyvalue(String value) 
	{
		srchfld.sendKeys(value);
		srchicn.click();
	}
	
	public void searchfnbyselecting()
	{
		srchfld.click();
		books.click();
		srchicn.click();
	}
	
	public void categorynavigation()
	{
		Actions act = new Actions(driver);
		act.moveToElement(men);
		act.perform();
		skncre.click();
	}
	
	public void addtocart()
	{
		prdt1.click();
		prdt2.click();
	}
	
	public WebElement addtocartcount()
	{
		return crtfld;
	}
	
	public void productnavigation()
	{
		product.click();
	}
	
	public void currencychange()
	{
		Actions act1 = new Actions(driver);
		act1.moveToElement(currency);
		act1.perform();
		usd.click();
	}
	
	public void footerlink()
	{
		footer.click();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	

}
