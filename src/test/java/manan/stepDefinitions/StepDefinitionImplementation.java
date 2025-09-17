package manan.stepDefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import rahulshettyacademy.TestComponent.BaseTest;
import rahulshettyacademy.pageObjects.CartPage;
import rahulshettyacademy.pageObjects.CheckoutPage;
import rahulshettyacademy.pageObjects.ConfirmationPage;
import rahulshettyacademy.pageObjects.LandingPage;
import rahulshettyacademy.pageObjects.ProductCatalogue;

public class StepDefinitionImplementation extends BaseTest {
	
	public LandingPage lp;
	public ProductCatalogue pG;
	public CartPage cP;
	public CheckoutPage checkoutPage;
	public ConfirmationPage cFPage;
	@Given("I landed on Ecommerce Page")
	public void I_landed_on_Ecommerce_Page() throws IOException {
		lp = launchApplication();
	}
	
	@Given("^Logged in with username (.+) and password (.+)$") //(.+) means that there is some outline parameter
	public void logged_in_username_and_password(String username, String password) {
		 pG = lP.loginApplication(username , password);
	}
	
	@When("^I add product (.+) to Cart$")
	public void i_add_product_to_cart(String productName) {
		List<WebElement> products = pG.getProductList();
		pG.addProductToCart(productName);
	}
	
	@And("^Checkout (.+) and submit the order$") //here you can use @When or @And
	public void checkout_and_submit_order(String productName) throws InterruptedException {
		cP = pG.goToCart();
		boolean cartProd = cP.getCartProductByName(productName);
		Assert.assertTrue(cartProd); //validations cannot be included in page object files
		checkoutPage = cP.clickCheckOut();
		checkoutPage.selectCountry("india");
		cFPage = checkoutPage.submitOrder();
	}
	
	@Then("{string} message is displayed on ConfirmationPage") // {string} means there is some static data in this line
	public void message_displayed(String string) {
		String confirmMsg = cFPage.verifyConfirmationMsg();
		Assert.assertTrue(confirmMsg.equalsIgnoreCase(string));
		driver.quit();
	}
	
	@Then("{string} message is displayed")
	public void message_displayed_error(String string) {
		Assert.assertEquals(string, lP.getErrorMsg());
		driver.quit();
	}

}
