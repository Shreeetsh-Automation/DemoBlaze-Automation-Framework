package tests;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductsPage;
import utilities.ConfigReader;

public class CheckoutTest extends BaseTest {
	
	@Test
	public void CheckoutDetails() throws InterruptedException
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
		myalert.accept();
		
		CartPage cp=new CartPage(driver);
		cp.Userclickcartbutton();
		cp.UserremoveProd();
		cp.userplaceOrder();
		
		CheckoutPage CP=new CheckoutPage(driver);
		CP.UserEnterName(cr.getPropertyValue("Name"));
		CP.UserEnterCountry(cr.getPropertyValue("Country"));
		CP.UserEnterCity(cr.getPropertyValue("City"));
		CP.UserEnterCard(cr.getPropertyValue("Creditcard"));
		CP.UserEnterMonth(cr.getPropertyValue("Month"));
		CP.UserEnterYear(cr.getPropertyValue("Year"));
		CP.UserClickPurchase();
		CP.getSuccessmsg();
		Assert.assertEquals(CP.getSuccessmsg(), "Thank you for your purchase!!");
	}

}
