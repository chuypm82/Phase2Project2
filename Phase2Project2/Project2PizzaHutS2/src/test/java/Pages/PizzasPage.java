package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PizzasPage {

	WebDriver driver;
	
	public PizzasPage(WebDriver driver) {
		this.driver = driver;
	}

	// Locators - Page Factory
	By lblPizzas = By.xpath("//h1[text()='Our Pizzas']");
	By lblPizza1 = By.xpath("//h2[text()='Fiery Schezwan Veggie']");
	By lblPizza2 = By.xpath("//h2[text()='Overloaded Veggies']");
	By lblPizza3 = By.xpath("(//h2[text()='Veggie Feast'])[1]");
	By lblPizza4 = By.xpath("//h2[text()='Mexican Fiesta']");
	By lblPizza5 = By.xpath("//h2[text()='Chilli Paneer Sizzle']");
	By btnPizza2 = By.xpath("(//h2[text()='Overloaded Veggies']/ancestor::div[1]/p)[2]");
	By lblPizza2Details = By.xpath("//h1[text()='Overloaded Veggies']");
	By lnkDrinks = By.xpath("(//a[text()='Drinks'])[1]");
	
	// Page actions
	public void verifyPizzasPage() {
		driver.findElement(lblPizzas).isDisplayed();
	}
	
	public void verifyPizza1Displayed() {
		driver.findElement(lblPizza1).isDisplayed();
	}
	
	public void verifyPizza2Displayed() {
		driver.findElement(lblPizza2).isDisplayed();
	}
	
	public void verifyPizza3Displayed() {
		driver.findElement(lblPizza3).isDisplayed();
	}
	
	public void verifyPizza4Displayed() {
		driver.findElement(lblPizza4).isDisplayed();
	}
	
	public void verifyPizza5Displayed() {
		driver.findElement(lblPizza5).isDisplayed();
	}
	
	public void selectViewPizza2() throws InterruptedException {
		driver.findElement(btnPizza2).click();
		Thread.sleep(2000);
	}
	
	public void verifyPizza2DetailsDisplayed() {
		driver.findElement(lblPizza2Details).isDisplayed();
	}
	
	public void clickOnDrinks() throws InterruptedException {
		driver.findElement(lnkDrinks).click();
		Thread.sleep(3000);
	}	
}
