package StepDef;

import Base.BaseTest;
import Pages.DealsPage;
import Pages.DrinksPage;
import Pages.HomePage;
import Pages.PizzasPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;

public class TestSteps extends BaseTest {
	
	protected HomePage homePage;
	protected DealsPage dealsPage;
	protected PizzasPage pizzasPage;
	protected DrinksPage drinksPage;

	@Given("^User launch Pizzahut application with (.+)$")
	public void launchApplication(String URL) {
		OpenBrowser(URL);
		homePage = new HomePage(driver);
		dealsPage = new DealsPage(driver);
		pizzasPage = new PizzasPage(driver);
		drinksPage = new DrinksPage(driver);
	}

	@When("User wait for auto location black pop up screen")
	public void waitForBlackScreen() {
		// Black screen does not open
		// Verify Delivery tab> Find your nearest hut section is displayed
		Assert.assertTrue(homePage.isNearStoreDisplayed());
	}

	@Then("User close the pop up screen")
	public void closeBlackScreen() {
		// Black screen does not open
		// Refresh page
		homePage.refreshPage();
	}

	@And("User see pop up for delivery asking for enter location")
	public void verifyDeliveryPopUp() {
		// Verify pop up Delivery
		Assert.assertTrue(homePage.isDeliveryPopUpDisplayed());
	}

	@Then("^User type address as (.+)$")
	public void enterAddress(String Address) {
		// Enter location for deliverys
		homePage.enterText(Address);
	}

	@When("User wait for the not currently delivering to your address black pop up screen")
	public void waitForBlackScreen2() {
		// User wait for not currently delivering to your address black screen
		// Addtional screen due to website outside the USA
		homePage.waitForAddressBlackScreen();
	}

	@And("User select first auto populate drop down option")
	public void selectFirstAddress() {
		// Select First Addres
		homePage.selectFirstAddress();
	}

	@When("User navigate to deails page")
	public void navigateToDetailsPage() {
		// Navigate to Deals page
		homePage.navigateToDealsPage();
	}

	@Then("User validate vegetarian radio button flag is off")
	public void verifyDealsPage() {
		// Verify Deals page is displayed
		dealsPage.verifyDealsPage();
	}
	
	@And("User clicks on Pizzas menu bar option")
	public void clickOnPizzas() throws InterruptedException {
		// Click on Pizzas
		dealsPage.clickOnPizzas();
	}
	
	@When("User select add button of any pizza from Recommended")
	public void verifyPizzasPage() {
		// Verify Pizzas page is displayed
		pizzasPage.verifyPizzasPage();
	}
	
	@Then("User see that the pizza is getting added under Your Basket")
	public void verifyPizza1isListed() {
		// Verify Fiery Schezwan Veggie is listed
		pizzasPage.verifyPizza1Displayed();
	}
	
	@And("User validate pizza price plus Tax is checkout price")
	public void verifyPizza2isListed() {
		// Verify Classic Corn is listed
		pizzasPage.verifyPizza2Displayed();
	}
	
	@Then("User validate checkout button contains Item count")
	public void verifyPizza3isListed() {
		// Verify Veggie Feast is listed
		pizzasPage.verifyPizza3Displayed();
	}
	
	@And("User validate checkout button contains total price count")
	public void verifyPizza4isListed() {
		// Verify Mexican Fiesta is listed
		pizzasPage.verifyPizza4Displayed();
	}
	
	@Then("User clicks on Drinks option")
	public void verifyPizza5isListed() {
		// Verify Chilli Paneer Sizzle is listed
		pizzasPage.verifyPizza5Displayed();
	}
	
	@And("User select Pepsi option to add into the Basket")
	public void selectViewPizza2() throws InterruptedException {
		// Select Classic Corn Pizza to view more details
		pizzasPage.selectViewPizza2();
	}
	
	@Then("User see 2 items are showing under checkout button")
	public void vesrifyPizza2Details() {
		// Verify Classic Corn Pizza Details page is displayed
		pizzasPage.verifyPizza2DetailsDisplayed();
	}
	
	@And("User see total price is now more than before")
	public void navigateToDriks() throws InterruptedException {
		// Navigate to Drinks page
		pizzasPage.clickOnDrinks();
	}
	
	@Then("User remove the Pizza item from Basket")
	public void verifyDrinksPage() {
		// Verify Drinks page is displayed
		drinksPage.verifyDrinksPage();
	}	
	
	@And("see Price tag got removed from the checkout button")
	public void verifySoda1isListed() {
		// Verify Pepsi is listed
		drinksPage.verifySoda1Displayed();
	}
	
	@And("User see 1 item showing in checkout button")
	public void verifySoda2isListed() {
		// Verify Jamuntini is listed
		drinksPage.verifySoda2Displayed();
	}
	
	@Then("User Clicks on Checkout button")
	public void selectViewDrink2() throws InterruptedException {
		// Select Jamuntini to view more details
		drinksPage.selectViewDrink2();
	}
	
	@And("User see minimum order required pop up is getting displayed")
	public void verifyDrink2DetailsDisplayed() throws InterruptedException {
		// Verify Jamuntini drink Details page is displayed
		drinksPage.verifyDrink2DetailsDisplayed();
	}

}