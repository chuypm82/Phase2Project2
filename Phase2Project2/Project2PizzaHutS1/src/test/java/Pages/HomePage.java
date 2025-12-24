package Pages;

import java.time.Duration;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

	WebDriver driver;
	
	public HomePage(WebDriver driver) {
		this.driver = driver;
	}

	// Locators - Page Factory
	By lblFindNearStore = By.xpath("//span[text()='Find your nearest Hut']");
	By lblDeliveryPopup = By.xpath("//span[text()='Delivery']");
	By txtEnterLocation = By.xpath("//input[contains(@placeholder,'location for delivery')]");
	By lblNotDelivering = By.xpath("//span[text()='Sorry, we are not currently']");
	By fmeInternal1 = By.xpath("//iframe[@title='Optimizely Internal Frame']");
	By lblNotAcceptingOrders = By.xpath("//span[contains(text(),'unable to accept online orders')]");
	By lblNearLoc1 = By.xpath("//input[contains(@placeholder,'location for delivery')]");
	By lblNearLoc1BlackScreen = By.xpath("(//span[contains(text(),'Takeaway ')]/ancestor::div[1]//div)[1]");
	By lnkDeals = By.xpath("//span[text()='Deals']");

	// Page actions
	public Boolean isNearStoreDisplayed() {
		return driver.findElement(lblFindNearStore).isDisplayed();
	}

	public void refreshPage() {
		driver.navigate().refresh();
	}

	public Boolean isDeliveryPopUpDisplayed() {
		return driver.findElement(lblDeliveryPopup).isDisplayed();
	}

	public void enterText(String text) {
		driver.findElement(txtEnterLocation).sendKeys(text);
	}

	public void waitForAddressBlackScreen() {
		// Switch Frame
		WebElement frameElement = driver.findElement(fmeInternal1);
		driver.switchTo().frame(frameElement);
		// Handle Dynamic message in black screen appears
		WebDriverWait blackScreen2Wait = new WebDriverWait(driver, Duration.ofMillis(5000));
		try {
			// Wait until the element is visible
			blackScreen2Wait.until(ExpectedConditions.visibilityOfElementLocated(lblNotDelivering));
			System.out.println("Dynamic element is visible. Interacting.");
		} catch (TimeoutException e) {
			System.out.println("Dynamic element did not appear within the timeout. Proceeding...");
			// Handle the case where the element never became visible
		}
		// Switch back to parent frame
		driver.switchTo().defaultContent();
	}

	public void selectFirstAddress() {
		driver.findElement(lblNearLoc1).sendKeys(Keys.RETURN);

		// Under the black screen select first option
		WebDriverWait firtsElemWait = new WebDriverWait(driver, Duration.ofMillis(5000));
		WebElement firstElem = firtsElemWait
				.until(ExpectedConditions.visibilityOfElementLocated(lblNearLoc1BlackScreen));
		firstElem.click();
		// Handle Dynamic message: unable to accept online orders
		WebDriverWait dynMsgWait = new WebDriverWait(driver, Duration.ofMillis(10000));
		try {
			// Wait until the element is visible
			WebElement dynMsgElement = dynMsgWait
					.until(ExpectedConditions.visibilityOfElementLocated(lblNotAcceptingOrders));
			System.out.println("Dynamic element is visible... Interacting...");
			Assert.assertTrue(dynMsgElement.isDisplayed());
		} catch (TimeoutException e) {
			// Handle the case where the element never became visible
			System.out.println("Dynamic element did not appear within the timeout. Proceeding...");
		}
	}

	public void navigateToDealsPage() {
		driver.findElement(lnkDeals).click();
	}

}
