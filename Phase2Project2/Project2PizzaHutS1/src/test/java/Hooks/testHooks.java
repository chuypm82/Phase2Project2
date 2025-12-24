package Hooks;

import org.openqa.selenium.WebDriver;

import Base.BaseTest;
import io.cucumber.java.AfterAll;
import io.cucumber.java.BeforeAll;

public class testHooks extends BaseTest{
	
	@BeforeAll
	public static void setup() {		
		System.out.println("Setup");	
	}
	
	@AfterAll
	public static void tearDown() {
		System.out.println("TearDown");
		//Close the driver session for the above feature file scenario using Cucumber hooks. 
		driver.close();
	}
}
