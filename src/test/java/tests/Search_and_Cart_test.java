package tests;


import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;

public class Search_and_Cart_test extends BaseClass {
	
	@Test(priority =45 )
	public void searchProduct()
	{
		sc.searchProdect();
	}
	
	@Test(priority = 46)
	public void product_1()
	{
		sc.product_1();
		sc.cart_1();
		d.navigate().back();
	}
	
	
	
	@Test(priority = 47)
	public void product_2()
	{
		sc.product_2();
		sc.cart_2();
		d.navigate().back();
	}
	
	@Test(priority = 48)
	public void product_3()
	{
		sc.product_3();
		sc.cart_3();
	}
	
	@Test(priority = 49)
	public void Cart_count() throws InterruptedException
	{
		Thread.sleep(1000);
		String actualCount=sc.Cart_count();
		String expCount="3";
		Assert.assertEquals(actualCount, expCount, "Count not match");
		System.out.println(sc.Cart_count());
		System.out.println();
	}
	
	@Test (priority = 50)
	public void Cart_click()
	{
		sc.Cart_click();
	}
	
	@Test (priority = 51)
	public void cart_Title()
	{
		String actualTitle=sc.Cart_page_Title();
		String expTitle="Your cart | M Store";
		Assert.assertEquals(actualTitle, expTitle,"Title not match on cart page");
	}
	
	@Test (priority = 52)
	public void cart_URL()
	{
		String actualurl=sc.Cart_page_URL();
		String expurl="https://mstoreonline.in/cart";
		Assert.assertEquals(actualurl, expurl,"URL not match on cart page");
	}
	

}
