package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import utilities.ConfigReader;

public class LoginTest extends BaseTest{
	
	@Test
	public void validLogin()
	{
		ConfigReader cr=new ConfigReader();
		LoginPage lp=new LoginPage(driver);
		lp.userclicklogin();
		lp.SetUsername(cr.getPropertyValue("UserName"));
		lp.setpwd(cr.getPropertyValue("Password"));
		lp.userloggedin();
		
	}

}
