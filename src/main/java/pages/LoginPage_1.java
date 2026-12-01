package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage_1 {
	WebDriver d;

   public  By usernameField  = By.xpath("//*[@id=\"login-email\"]");
    public By passwordField  = By.xpath("//*[@id=\"login-password\"]");
     By loginButton    = By.xpath("/html/body/main/div/div/div/div[2]/form/button");
     
    public LoginPage_1(WebDriver d) {
    	this.d=d;
    }
    
    public boolean verifySignin()
    {
    	return d.findElement(By.xpath("/html/body/header/div/div/a[1]/span")).isEnabled();
		 
    }
    
    public void signinPage()
    {
    	d.findElement(By.xpath("/html/body/header/div/div/a[1]/span")).click();
    }
    
    public String verifyEmail() {
    	return d.findElement(By.xpath("/html/body/main/div/div/div/div[2]/form/div[1]/label")).getText();
    }
    
    public String verifyPassword() {
    	return d.findElement(By.xpath("/html/body/main/div/div/div/div[2]/form/div[2]/label")).getText();
    }
    
    public boolean verifySigninEnable() {
    	return d.findElement(loginButton).isEnabled();
    	
    }
    
    public String verifySigninText()
    {
    	return d.findElement(loginButton).getText();
    }

    public void enterMailandPass(String mail,String password)
    { 
    	d.findElement(usernameField).sendKeys(mail);
    	d.findElement(passwordField).sendKeys(password);
    }
    
    public void clickLogin()
    { 
    	d.findElement(loginButton).click();
    }


    
}
