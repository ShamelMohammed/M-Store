package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class Search_and_Cart_Page_3 {
	
	
	WebDriver d;
	
	By searchBox=By.xpath("//*[@id=\"site-search\"]");
	By product1=By.xpath("/html/body/main/div/div[3]/article[1]/div[2]/a");
	By cart1=By.xpath("/html/body/main/div/div[2]/div[2]/div[4]/button");
	By product2=By.xpath("/html/body/main/div/div[3]/article[2]/div[2]/a");
	By cart2=By.xpath("/html/body/main/div/div[2]/div[2]/div[4]/button");
	By product3=By.xpath("/html/body/main/div/div[3]/article[13]/div[2]/a");
	By cart3=By.xpath("/html/body/main/div/div[2]/div[2]/div[4]/button");
	By Kart=By.xpath("/html/body/header/div/div/a[2]/span[1]/span");
	

	
	
	public Search_and_Cart_Page_3(WebDriver d) {
		this.d=d;
	}
	
	public void searchProdect()
	{
		d.findElement(searchBox).sendKeys("Pen",Keys.ENTER);
	}
	public void product_1()
	{
		d.findElement(product1).click();
	}
	
	public void cart_1()
	{
		d.findElement(cart1).click();
	}
	
	public void product_2()
	{
		d.findElement(product2).click();
	}
	public void cart_2()
	{
		d.findElement(cart2).click();;
	}
	
	public void product_3()
	{
		d.findElement(product3).click();
	}
	public void cart_3()
	{
		d.findElement(cart3).click();
	}
	
	public String Cart_count()
	{
		return d.findElement(Kart).getText();
		
	}
	
	public void Cart_click()
	{
		d.findElement(Kart).click();
	}
	
	public String Cart_page_Title()
	{
		return d.getTitle();
	}
	public String Cart_page_URL()
	{
		return d.getCurrentUrl();
	}
	
	
	

}
