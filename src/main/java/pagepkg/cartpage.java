package pagepkg;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class cartpage {

	
	WebDriver driver;
	
	
	
	@FindBy(xpath="//*[@id=\"cart\"]/div/div[1]/table/tbody/tr[2]/td[1]/a/img")
	public WebElement crtitems;
	
	@FindBy(xpath="//*[@id=\"cart_quantity50\"]")
	public WebElement prdqnty;
	
	@FindBy(xpath="//*[@id=\"cart_update\"]")
	public WebElement update;
	
	@FindBy(xpath="//*[@id=\"cart\"]/div/div[1]/table/tbody/tr[2]/td[7]/a/i")
	public WebElement remove;
	
	@FindBy(xpath="//*[@id=\"cart\"]/div/div/table/tbody/tr/td/a/i")
	List<WebElement> items;
	
	@FindBy(xpath="//*[@id=\"coupon_coupon\"]")
	public WebElement cpn;
	
	@FindBy(xpath="//*[@id=\"estimate_postcode\"]")
	public WebElement zip;
	
	@FindBy(xpath="//*[@id=\"cart\"]/div/div[3]/div/a[1]")
	public WebElement conshop;
	
	
	
	
	
	
	
	
	
	public cartpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}








	public WebElement itemsincart()
	{
		return crtitems;
	}
	
	public String quantitycheck(String value)
	{
		prdqnty.clear();
		prdqnty.sendKeys(value);
		String actualvalue=prdqnty.getAttribute("value");
		return actualvalue;
	}
	
	public void updatebtn()
	{
		update.click();
	}
	
	public void removebtn1()
	{
		remove.click();
	}
	
    public List<WebElement> itemsincartremove()
    {
    	return items;
    }
    
    
    public WebElement couponverify()
    {
    	return cpn;
    }
    
    public WebElement zipcodeverify()
    {
    	return zip;
    }
    
    public void continueshop()
    {
    	conshop.click();;
    }
	
	
	
	
	
	
	
	
	
	
}
