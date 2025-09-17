package rahulshettyacademy.Tests;

import java.io.IOException;
import rahulshettyacademy.TestComponent.Retry;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;



import rahulshettyacademy.TestComponent.BaseTest;
import rahulshettyacademy.pageObjects.CartPage;
import rahulshettyacademy.pageObjects.CheckoutPage;
import rahulshettyacademy.pageObjects.ConfirmationPage;
import rahulshettyacademy.pageObjects.LandingPage;
import rahulshettyacademy.pageObjects.ProductCatalogue;

public class ErrorValidation_2 extends BaseTest {

	
	@Test(groups= {"ErrorHandling"},retryAnalyzer=Retry.class)//giving knowledge of retry class
	public void ErrorTest() throws IOException{ 
		
		//lets give wrong email or password
				ProductCatalogue pG = lP.loginApplication("john2025@gmail.com", "William@12");
				Assert.assertEquals("Incorrect email or password.", lP.getErrorMsg());
				
				
				
		
	
	}
}
		
		
		
		
		
		

		
	


