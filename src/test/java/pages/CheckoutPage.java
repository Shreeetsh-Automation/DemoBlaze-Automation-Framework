package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage {
	public WebDriver driver;
	
	public CheckoutPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//input[@id='name']")
	WebElement firstname;
	
	@FindBy(xpath="//input[@id='country']")
	WebElement country;
	
	@FindBy(xpath="//input[@id='city']")
	WebElement city;
	
	@FindBy(xpath="//input[@id='card']")
	WebElement card;
	
	@FindBy(xpath="//input[@id='month']")
	WebElement month;
	
	@FindBy(xpath="//input[@id='year']")
	WebElement year;
	
	@FindBy(xpath="//button[normalize-space()='Purchase']")
	WebElement purchasebtn;
	
	@FindBy(xpath="//h2[normalize-space()='Thank you for your purchase!']")
	WebElement SuccessMsg;
	
	public void UserEnterName(String FN)
	{
		firstname.sendKeys(FN);
	}
	
	public void UserEnterCountry(String C)
	{
		country.sendKeys(C);
	}
	
	public void UserEnterCity(String Ct)
	{
		city.sendKeys(Ct);
	}
	
	public void UserEnterCard(String c)
	{
		card.sendKeys(c);
	}
	
	public void UserEnterMonth(String m)
	{
		month.sendKeys(m);
	}
	
	public void UserEnterYear(String Y)
	{
		year.sendKeys(Y);
	}
	
	public void UserClickPurchase()
	{
		purchasebtn.click();
	}
	
	public String getSuccessmsg()
	{
		return SuccessMsg.getText();
	}
	

}
