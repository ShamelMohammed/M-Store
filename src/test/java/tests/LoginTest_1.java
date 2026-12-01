package tests;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;

public class LoginTest_1 extends BaseClass{
	
	@Test(priority = 1)
	public void verifytxtonSignin()
	{
		String actualtxt=lp.verifySigninText();
		String expTxt="Sign in";
		Assert.assertEquals(actualtxt, expTxt,"Text not match on Email:(");
	}
	@Test(priority = 1)
	public void gotoLoginpage()
	{
		lp.signinPage();
	}
	
	@Test(priority = 2)
	public void verifyEmail()
	{
		String actualtxt=lp.verifyEmail();
		String expTxt="Email address";
		Assert.assertEquals(actualtxt, expTxt,"Text not match on Email:(");
	}
	
	@Test(priority = 3)
	public void verifyPassword()
	{
		String actualtxt=lp.verifyPassword();
		String expTxt="Password";
		Assert.assertEquals(actualtxt, expTxt,"Text not match on Password:(");
	}
	
	@Test(priority = 4)
	public void signinText()
	{
		String actualtxt=lp.verifySigninText();
		String expTxt="Sign in";
		Assert.assertEquals(actualtxt, expTxt,"Text not match on Sign in :(");
	}
	
	@Test(priority = 5)
	public void signinEnable()
	{
		Assert.assertTrue(lp.verifySigninEnable());
	}
	
	@Test(priority = 6)
	public void enterMailandPassword()
	{
		lp.enterMailandPass("kuchbhi123@gmail.com", "kattorta098");
		d.findElement(lp.usernameField).clear();
		d.findElement(lp.passwordField).clear();
		lp.enterMailandPass("testingthis123@gmail.com", "Thistest098");
	}
	
	@Test(priority = 7)
	public void clicklogin()
	
	{
		lp.clickLogin();
		WebDriverWait wait=new WebDriverWait(d, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.urlToBe("https://mstoreonline.in/"));
	}
	
}
