package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import net.bytebuddy.asm.Advice.Enter;

public class HomePage_2 {
	
	public WebDriver d;
	
	
	
		By logo=By.xpath("/html/body/header/div/a/img");
		By logotxt=By.xpath("/html/body/header/div/a/span");
		By searchBox=By.xpath("//*[@id=\"site-search\"]");
		By cart=By.xpath("/html/body/header/div/div/a[2]/span[2]");
		By category=By.xpath("/html/body/header/nav/div[1]/button");
		By pens=By.xpath("/html/body/header/nav/div[1]/div/a[1]");
		By office=By.xpath("/html/body/header/nav/div[1]/div/a[2]");
		By registernotebook=By.xpath("/html/body/header/nav/div[1]/div/a[3]");
		By DrawingandCraft=By.xpath("/html/body/header/nav/div[1]/div/a[4]");
		By packing=By.xpath("/html/body/header/nav/div[1]/div/a[5]");
		By computer=By.xpath("/html/body/header/nav/div[1]/div/a[6]");
		By housekeeping=By.xpath("/html/body/header/nav/div[1]/div/a[7]");
		By personalCare=By.xpath("/html/body/header/nav/div[1]/div/a[8]");
		By pvcFile=By.xpath("/html/body/header/nav/div[1]/div/a[9]");
		By hotMoving=By.xpath("/html/body/main/section[3]/div/div[1]/h2");
		By newinStore=By.xpath("/html/body/main/section[4]/div/div[1]/h2");
		By board=By.xpath("/html/body/main/section[3]/div/div[2]/article[1]/div[1]");
		By productPrice=By.xpath("/html/body/main/section[3]/div/div[2]/article[1]/div[2]/div/div/div/span[1]");
		By inStoke=By.xpath("/html/body/main/section[3]/div/div[2]/article[1]/div[2]/div/div/span");
		By AboutUs=By.xpath("/html/body/footer/div[1]/div[3]/ul/li[1]/a");
		By location=By.xpath("/html/body/footer/div[1]/div[4]/ul/li[1]/span");
		By contactnum=By.xpath("/html/body/footer/div[1]/div[4]/ul/li[3]/span/a[1]");
		By mail=By.xpath("/html/body/footer/div[1]/div[4]/ul/li[4]/a");
		By allcategoryinside=By.xpath("/html/body/header/nav/div[2]/div");		
		
	
	public HomePage_2(WebDriver d) {
		this.d=d;
	}
	
	
	public boolean verifyLogo()
	{
		return d.findElement(logo).isDisplayed();
		
	}
	
	public boolean logoTxtisEnable()
	{
		return d.findElement(logotxt).isEnabled();
	}
	
	public boolean searchBoxVisible() {
		return d.findElement(searchBox).isDisplayed();
		
	}
	
	public boolean searchBoxEnable() {
		return d.findElement(searchBox).isEnabled();
		
	}
	
	public boolean verifySignin()
    {
    	return d.findElement(By.xpath("/html/body/header/div/div/a[1]/span")).isEnabled();
		 
    }
	
	public boolean verifyCart()
	{
		return d.findElement(cart).isDisplayed();
		
	}
	
	public boolean verifyAllcategory()
	{
		return d.findElement(category).isDisplayed();
		
	}
	
	public boolean verifyPens() {
		return d.findElement(pens).isDisplayed();
		
	}
	
	public boolean verifyOffice() {
		return d.findElement(office).isDisplayed();
		
	}
	
	public boolean verifyRegisterandNotebook() {
		return d.findElement(registernotebook).isDisplayed();
		
	}
	
	public boolean verifyDrwaingandCraft() {
		return d.findElement(DrawingandCraft).isDisplayed();
		
	}
	
	public boolean verifyPacking() {
		return d.findElement(packing).isDisplayed();
		
	}
	
	public boolean verifyComputerPeripherals() {
		return d.findElement(computer).isDisplayed();
		
	}
	
	public boolean verifyHousekeepingMaterials() {
		return d.findElement(housekeeping).isDisplayed();
		
	}
	
	public boolean verifyPersonalCare() {
		return d.findElement(personalCare).isDisplayed();
		
	}
	
	public boolean verifyPvcFile() {
		return d.findElement(pvcFile).isDisplayed();
		
	}
	
	public String verifyHotMovingProduct()
	{
		return d.findElement(hotMoving).getText();
		
	}
	
	public String verifyNewinStore()
	{
		return d.findElement(newinStore).getText();
		
	}
	
	public boolean verifyProductName()
	{
		return d.findElement(board).isDisplayed();
	}
	
	public String verifyProductPrice()
	{
		return d.findElement(productPrice).getText();
	}
	
	public boolean verifyProductinStoke()
	{
		return d.findElement(inStoke).isDisplayed();
	}
	
	public boolean verifyAboutUs()
	{
		return d.findElement(AboutUs).isDisplayed();
	}
	
	public boolean verifyAboutUsEnbl()
	{
		return d.findElement(AboutUs).isEnabled();
	}
	
	public String verifyLocation()
	{
		return d.findElement(location).getText();
	}
	
	
	public String verifyContactNumber()
	{
		return d.findElement(contactnum).getText();
	}
	
	public boolean verifyContactNumberEnbl()
	{
		return d.findElement(contactnum).isEnabled();
	}
	
	public String verifyMail()
	{
		return d.findElement(mail).getText();
	}
	
	public boolean verifyMailEnbl()
	{
		return d.findElement(mail).isEnabled();
	}
	
	public void allCategoryclick() {
		d.findElement(category).click();
	}
	
	public String allCategoryInside()
	{
		
		return d.findElement(allcategoryinside).getText();
		
	}
	
	public void penClick() {
		WebDriverWait wait=new WebDriverWait(d, Duration.ofSeconds(20));
		d.findElement(pens).click();
		wait.until(ExpectedConditions.urlContains("pens"));
	}
	
	public void officeClick() {
		WebDriverWait wait=new WebDriverWait(d, Duration.ofSeconds(20));
		d.findElement(office).click();
		wait.until(ExpectedConditions.urlContains("office"));
	}
	
	public void registerClick() {
		WebDriverWait wait=new WebDriverWait(d, Duration.ofSeconds(20));
		d.findElement(registernotebook).click();
		wait.until(ExpectedConditions.urlContains("register"));
		
	}
	
	public void drawingClick() {
		WebDriverWait wait=new WebDriverWait(d, Duration.ofSeconds(20));
		d.findElement(DrawingandCraft).click();
		wait.until(ExpectedConditions.urlContains("drawing"));
	}
	
	public void packingClick() {
		WebDriverWait wait=new WebDriverWait(d, Duration.ofSeconds(20));
		d.findElement(packing).click();
		wait.until(ExpectedConditions.urlContains("packing"));
	}
	
	public void computerClick() {
		WebDriverWait wait=new WebDriverWait(d, Duration.ofSeconds(20));
		d.findElement(computer).click();
		wait.until(ExpectedConditions.urlContains("computer"));
	}
	
	public void housekeepingClick() {
		WebDriverWait wait=new WebDriverWait(d, Duration.ofSeconds(20));
		d.findElement(housekeeping).click();
		wait.until(ExpectedConditions.urlContains("house"));
	}
	
	
	
	
	
	
	
	

}
