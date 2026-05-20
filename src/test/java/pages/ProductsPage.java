package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductsPage {
	public WebDriver driver;
	
	public ProductsPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//a[normalize-space()='Samsung galaxy s6']")
	WebElement Prdbtn;
	
	@FindBy(xpath="//div[@id='more-information']")
	WebElement PrdDsc;
	
	@FindBy(xpath="//a[normalize-space()='Add to cart']")
	WebElement CartBtn;
	
	@FindBy(xpath="//li[@class='nav-item active']//a[@class='nav-link']")
	WebElement Homebtn;
	
	@FindBy(xpath="//a[normalize-space()='Nokia lumia 1520']")
	WebElement Prdbtn2;
	
	@FindBy(xpath="//a[normalize-space()='Add to cart']")
	WebElement CartBtn2;
	
	public void Productclick()
	{
		Prdbtn.click();
	}
	
	public String ProductDescription()
			{
		      return PrdDsc.getText();
			}
	
	public void Cartbtnclick()
	{
		CartBtn.click();
	}
	
	public void UserClickHome()
	{
		Homebtn.click();
	}
	
	public void UserSelectSecondProduct()
	{
		Prdbtn2.click();
	}
	
	public void Useraddtocart()
	{
		CartBtn2.click();
	}

}
