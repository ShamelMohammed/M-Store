package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;

public class HomeTest_2 extends BaseClass {
	
	@Test(priority = 8)
	public void logo()
	{
		Assert.assertTrue(hp.verifyLogo());
	}
	
	@Test(priority = 9)
	public void logoTxtEnable()
	{
		Assert.assertTrue(hp.logoTxtisEnable());
		
	}
	
	@Test(priority = 10)
	public void pageTitle()
	{
		String actualTitle=d.getTitle();
		String expTitle="M Store – Office Stationery Supplier in Waluj MIDC, Aurangabad";
		Assert.assertEquals(actualTitle, expTitle,"Title not match on homepage");
	}
	

	@Test(priority = 11)
	public void visibleofSearchBox()
	{
		Assert.assertTrue(hp.searchBoxVisible());
	}

	@Test(priority = 12)
	public void searchboxEnbl() {
		Assert.assertTrue(hp.searchBoxEnable());
	}
	
	@Test(priority = 13)
	public void verifyCart() {
		Assert.assertTrue(hp.verifyCart());
		System.out.println("Cart= "+hp.verifyCart());
		System.out.println();
	}
	@Test(priority = 14)
	public void verifyAllCategory() {
		Assert.assertTrue(hp.verifyAllcategory());
		System.out.println("AllCatgory= "+hp.verifyAllcategory());
		System.out.println();
	}
	
	@Test(priority = 15)
	public void verifyPens() {
		Assert.assertTrue(hp.verifyPens());
		System.out.println("Pens= "+hp.verifyPens());
		System.out.println();
	}
	
	@Test(priority = 16)
	public void verifyOffice() {
		Assert.assertTrue(hp.verifyOffice());
		System.out.println("Office= "+hp.verifyOffice());
		System.out.println();
	}
	
	@Test(priority = 17)
	public void verifyRegisterandNote() {
		Assert.assertTrue(hp.verifyRegisterandNotebook());
		System.out.println("Register&Notebook= "+hp.verifyRegisterandNotebook());
		System.out.println();
	}
	
	@Test(priority = 18)
	public void verifyDrawingandCraft() {
		Assert.assertTrue(hp.verifyDrwaingandCraft());
		System.out.println("Drawing & Crafting= "+hp.verifyDrwaingandCraft());
		System.out.println();
	}
	
	@Test(priority = 19)
	public void verifyPackingandMaterials() {
		Assert.assertTrue(hp.verifyPacking());
		System.out.println("Packing Materials= "+hp.verifyPacking());
		System.out.println();
	}
	
	@Test(priority = 20)
	public void verifyComputerPeripherals() {
		Assert.assertTrue(hp.verifyComputerPeripherals());
		System.out.println("Computer Peripherals= "+hp.verifyComputerPeripherals());
		System.out.println();
	}
	
	@Test(priority = 21)
	public void verifyHousekeepingMaterials() {
		Assert.assertTrue(hp.verifyHousekeepingMaterials());
		System.out.println("Housekeeping Materials= "+hp.verifyHousekeepingMaterials());
		System.out.println();
	}
	
	@Test(priority = 22)
	public void verifyPersonalCare() {
		Assert.assertTrue(hp.verifyComputerPeripherals());
		System.out.println("Personal care= "+hp.verifyPersonalCare());
		System.out.println();
	}
	
	@Test(priority = 23)
	public void verifyPVCfiles() {
		Assert.assertTrue(hp.verifyPvcFile());
		System.out.println("PP/PVC Files & Folders= "+hp.verifyPvcFile());
		System.out.println();
	}
	
	@Test(priority = 24)
	public void verifyHotMovingProduct() {
		String actualTxt=hp.verifyHotMovingProduct();
		String exptxt="Hot moving products";
		Assert.assertEquals(actualTxt, exptxt,"Text not match");
	}
	
	@Test(priority = 25)
	public void verifyNewinStore() {
		String actualTxt=hp.verifyNewinStore();
		String exptxt="New in store";
		Assert.assertEquals(actualTxt, exptxt,"Text not match");
	}
	
	@Test(priority = 26)
	public void verifyproductName() {
		Assert.assertTrue(hp.verifyProductName());
		System.out.println("Product of board= "+hp.verifyProductName());
		System.out.println();
	}
	
	@Test(priority = 27)
	public void verifyProductPrice() {
		String actualTxt=hp.verifyProductPrice();
		String exptxt="₹699.00";
		Assert.assertEquals(actualTxt, exptxt,"Price not match");
	}
	
	@Test(priority = 28)
	public void verifyProductInStoke() {
		Assert.assertTrue(hp.verifyProductinStoke());
		System.out.println("Product in Stoke= "+hp.verifyProductinStoke());
		System.out.println();
	}
	
	@Test(priority = 29)
	public void verifyAboutus() {
		Assert.assertTrue(hp.verifyAboutUs());
		System.out.println("About Us = "+hp.verifyAboutUs());
		System.out.println();
	}
	
	@Test(priority = 30)
	public void verifyAbouUsEnabl() {
		Assert.assertTrue(hp.verifyAboutUsEnbl());
		System.out.println("About Us Enable= "+hp.verifyAboutUsEnbl());
		System.out.println();
	}
	
	@Test(priority = 31)
	public void verifyLocation() {
		String actualTxt=hp.verifyLocation();
		String exptxt="X-21, Commercial Complex, Beside Saraswat Bank, MIDC Waluj, Chhatrapati Sambhajinagar (Aurangabad) – 431136, Maharashtra";
		Assert.assertEquals(actualTxt, exptxt,"Text not match");
	}
	
	@Test(priority = 32)
	public void verifyContactNumber() {
		String actualTxt=hp.verifyContactNumber();
		String exptxt="+91 94222 06883";
		Assert.assertEquals(actualTxt, exptxt,"Number not match");
	}
	
	@Test(priority = 33)
	public void verifyContactNumberEnable() {
		Assert.assertTrue(hp.verifyContactNumberEnbl());
		System.out.println("Contact Number= "+hp.verifyContactNumberEnbl());
		System.out.println();
	}
	
	@Test(priority = 34)
	public void verifyMailID() {
		String actualTxt=hp.verifyMail();
		String exptxt="info@mstoreonline.in";
		Assert.assertEquals(actualTxt, exptxt,"Mail ID not match");
	}
	
	@Test(priority = 35)
	public void verifyMailEnable() {
		Assert.assertTrue(hp.verifyMailEnbl());
		System.out.println("Mail ID= "+hp.verifyMailEnbl());
		System.out.println();
	
	}
	
	@Test(priority = 36)
	public void AllCategoryClick()
	{
		hp.allCategoryclick();
	}
	
	@Test(priority = 37)
	public void AllCategoryInside()
	{
		System.out.println(hp.allCategoryInside());
		System.out.println();
	}
	
	@Test(priority = 38)
	public void penClick()
	{
		hp.penClick();
	}
	@Test(priority = 39)
	public void officeClick()
	{
		hp.officeClick();
	}
	@Test(priority = 40)
	public void registerClick()
	{
		hp.registerClick();
	}
	
	@Test(priority = 41)
	public void drawingClick()
	{
		hp.drawingClick();
	}
	
	@Test(priority = 42)
	public void packingClick()
	{
		hp.packingClick();
	}
	@Test(priority = 43)
	public void computerClick()
	{
		hp.computerClick();
	}
	@Test(priority = 44)
	public void housekeepingClick()
	{
		hp.housekeepingClick();
	}
}
