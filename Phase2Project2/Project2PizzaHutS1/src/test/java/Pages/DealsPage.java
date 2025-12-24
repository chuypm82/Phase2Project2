package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DealsPage {
	
	WebDriver driver;
	
	public DealsPage(WebDriver driver) {
		this.driver = driver;
	}

	// Locators - Page Factory
	By lnkDeals = By.xpath("//h1[text()='Our Deals']");
	By lnkPizzas = By.xpath("//a[text()='Pizzas']");

	// Page actions
	public void verifyDealsPage() {
		driver.findElement(lnkDeals).isDisplayed();
	}
	
	public void clickOnPizzas() throws InterruptedException {
		driver.findElement(lnkPizzas).click();
		Thread.sleep(3000);
	}

}
