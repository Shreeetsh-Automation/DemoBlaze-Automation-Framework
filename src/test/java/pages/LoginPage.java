package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	public WebDriver driver;
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	//locators
	@FindBy(xpath="//a[@id='login2']")
	WebElement LogBtn;
	
	@FindBy(xpath="//input[@id='loginusername']")
	WebElement Username;
	
	@FindBy(xpath="//input[@id='loginpassword']")
	WebElement password;
	
	@FindBy(xpath="//button[normalize-space()='Log in']")
	WebElement loginbtn;
	
	//ActionMethods
	public void userclicklogin()
	{
		LogBtn.click();
	}
	
	public void SetUsername(String UN)
	{
		Username.sendKeys(UN);
	}
	
	public void setpwd(String pd)
	{
		password.sendKeys(pd);
	}
	
	public void userloggedin()
	{
		loginbtn.click();
	}
	

}
