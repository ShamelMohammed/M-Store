package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import pages.HomePage_2;
import pages.LoginPage_1;
import pages.Search_and_Cart_Page_3;

public class BaseClass {
	
		
		public static WebDriver d;
		public LoginPage_1 lp;
		public HomePage_2 hp;
		public Search_and_Cart_Page_3 sc;
		
		
		@BeforeTest
		public void start()
		{
			d=new ChromeDriver();
			d.get("https://mstoreonline.in");
			d.manage().window().maximize();
		}
		
		@BeforeMethod
		public void methd()
		{
			lp=new LoginPage_1(d);
			hp=new HomePage_2(d);
			sc=new Search_and_Cart_Page_3(d);
			
			
		}
		
//		@AfterTest
//		public void end() throws InterruptedException {
//			Thread.sleep(1000);
//			d.quit();
//		}
		
		

	}



