package tests;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductsPage;
import utilities.ConfigReader;

public class CartTest extends BaseTest {
	
	@Test
	public void CartDetails() throws InterruptedException
	{
		ConfigReader cr=new ConfigReader();
		LoginPage lp=new LoginPage(driver);
		lp.userclicklogin();
		lp.SetUsername(cr.getPropertyValue("UserName"));
		lp.setpwd(cr.getPropertyValue("Password"));
		lp.userloggedin();
		Thread.sleep(3000);
		
		ProductsPage pp=new ProductsPage(driver);
		pp.Productclick();
		System.out.println(pp.ProductDescription());
		pp.Cartbtnclick();
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.alertIsPresent());
		Alert myalert=driver.switchTo().alert();
		myalert.accept();
		pp.UserClickHome();
		pp.UserSelectSecondProduct();
		pp.Useraddtocart();
		wait.until(ExpectedConditions.alertIsPresent());
		Alert myalert2=driver.switchTo().alert();
		myalert2.accept();
		
		CartPage cp=new CartPage(driver);
		cp.Userclickcartbutton();
		cp.UserremoveProd();
		cp.userplaceOrder();
	}

}
