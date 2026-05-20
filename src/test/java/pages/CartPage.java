package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {
	public WebDriver driver;
	
	public CartPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//a[@id='cartur']")
	WebElement cartbutton;
	
	@FindBy(xpath="//a[normalize-space()='Delete']")
	WebElement removebtn;
	
	@FindBy(xpath="//button[normalize-space()='Place Order']")
	WebElement placeorderbtn;
	
	public void Userclickcartbutton()
	{
		cartbutton.click();
	}
	
	public void UserremoveProd()
	{
		removebtn.click();
	}
	public void  userplaceOrder()
	{
		placeorderbtn.click();
	}
	
	

}
