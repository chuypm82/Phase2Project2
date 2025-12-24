package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DrinksPage {
	
	WebDriver driver;
	
	public DrinksPage(WebDriver driver) {
		this.driver = driver;
	}

	// Locators - Page Factory
	By lblLinksPageTitle = By.xpath("//h1[text()='Our Drinks']");
	By lblSoda1 = By.xpath("//h2[text()='Pepsi - 475ml']");
	By lblSoda2 = By.xpath("//h2[text()='Pepsi Zero Sugar']");
	By btnSoda2 = By.xpath("(//h2[text()='Pepsi Zero Sugar']/ancestor::div[1]//p)[2]");
	By lblSoda2Details = By.xpath("//h1[text()='Pepsi Zero Sugar']");
	
	// Page actions
	public void verifyDrinksPage() {
		driver.findElement(lblLinksPageTitle).isDisplayed();
	}
	
	public void verifySoda1Displayed() {
		driver.findElement(lblSoda1).isDisplayed();
	}
	
	public void verifySoda2Displayed() {
		driver.findElement(lblSoda2).isDisplayed();
	}
	
	public void selectViewDrink2() throws InterruptedException {
		driver.findElement(btnSoda2).click();
		Thread.sleep(3000);
	}
	
	public String verifyDrink2DetailsDisplayed() throws InterruptedException {
		driver.findElement(lblSoda2Details).isDisplayed();
		Thread.sleep(3000);
		return driver.findElement(lblSoda2Details).getText();
	}
}
