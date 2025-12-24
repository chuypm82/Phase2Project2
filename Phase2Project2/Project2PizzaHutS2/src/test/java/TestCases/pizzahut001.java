package TestCases;

import java.io.IOException;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.Parameters;
import Base.BaseTest;
import Pages.DealsPage;
import Pages.DrinksPage;
import Pages.HomePage;
import Pages.PizzasPage;

public class pizzahut001 extends BaseTest {
	//String Address = "Lulu Mall, Bangalore";
	//String dealsURL = "https://www.pizzahut.co.in/menu/deals";
	String actualURL;
	String pageHeader;

	@Test
	@Parameters({"address","dealsurl"})
	public void testpizzahut001(String Address, String dealsURL) throws InterruptedException, IOException {
		HomePage homePage = new HomePage(driver);
		DealsPage dealsPage = new DealsPage(driver);
		PizzasPage pizzasPage = new PizzasPage(driver);
		DrinksPage drinksPage = new DrinksPage(driver);
		// System.out.println("Name browser is " + browserName);
		String actualURL = homePage.getURL();
		Assert.assertEquals(actualURL, getTestvalue("URL"));
		// A black color auto pop up screen will be displayed. Close it
		// Refresh page		
		homePage.refreshPage();
		// Then, set the user delivery location as Lulu Mall, Bangalore
		homePage.enterText(Address);
		homePage.waitForAddressBlackScreen();
		homePage.selectFirstAddress();
		// Navigate to Deals page
		homePage.navigateToDealsPage();		
		//The user is now on the Deals page. Validate that the URL has text as ‘deals’ 
		actualURL = homePage.getURL();
		Assert.assertEquals(actualURL, dealsURL);
		//Go to sides and add any item that is below 200 
		// Verify Deals page is displayed
		dealsPage.verifyDealsPage();
		//Validate that the product is added under Basket but checkout button price item is still now showing 
		// Click on Pizzas
		dealsPage.clickOnPizzas();
		//Navigate to the Drinks page 	
		// Verify Pizzas page is displayed
		pizzasPage.verifyPizzasPage();
		//Add any two drinks so that total cart pricing is more than 200 
		// Verify Fiery Schezwan Veggie is listed
		pizzasPage.verifyPizza1Displayed();
		//Click on the Checkout button. The user will be navigated to the checkout page 
		// Verify Overloaded Veggies is listed
		pizzasPage.verifyPizza2Displayed();
		//Validate that the Online Payment radio button is selected by default 
		// Verify Veggie Feast is listed
		pizzasPage.verifyPizza3Displayed();
		//Change the Payment option to Cash 
		// Verify Mexican Fiesta is listed
		pizzasPage.verifyPizza4Displayed();
		//Validate that the I agree checkbox is checked by default 
		// Verify Chilli Paneer Sizzle is listed
		pizzasPage.verifyPizza5Displayed();
		//Enter name, mobile, and email address 
		// Select Overloaded Veggies Pizza to view more details
		pizzasPage.selectViewPizza2();
		//Click on the Apply Gift Card link 
		// Verify Overloaded Veggies Pizza Details page is displayed
		pizzasPage.verifyPizza2DetailsDisplayed();
		//A pop up should appear. Click on the Voucher 
		// Navigate to Drinks page
		pizzasPage.clickOnDrinks();
		//Give the Voucher code as 12345 and submit 
		// Verify Drinks page is displayed
		drinksPage.verifyDrinksPage();
		//Validate if an error is coming that the number is incorrect 
		// Verify Pepsi is listed
		drinksPage.verifySoda1Displayed();
		//Close the voucher pop up 
		// Verify Pepsi Zero is listed
		drinksPage.verifySoda2Displayed();
		//The user should again navigate to your Basket page. 
		// Select Pepsi Zero to view more details
		drinksPage.selectViewDrink2();
		// Verify Pepsi Zero drink Details page is displayed
		pageHeader = drinksPage.verifyDrink2DetailsDisplayed();
		Assert.assertEquals("Pepsi Zero Sugar", pageHeader);		
	}
}
