package rahulshettyacademy.Tests;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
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
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import rahulshettyacademy.TestComponent.BaseTest;
import rahulshettyacademy.pageObjects.CartPage;
import rahulshettyacademy.pageObjects.CheckoutPage;
import rahulshettyacademy.pageObjects.ConfirmationPage;
import rahulshettyacademy.pageObjects.LandingPage;
import rahulshettyacademy.pageObjects.OrderPage;
import rahulshettyacademy.pageObjects.ProductCatalogue;

public class StandAloneTest_1 extends BaseTest {

	//String productName = "ZARA COAT 3";
	@Test(dataProvider="getData",groups= {"Purchase"})
	public void standAlone(HashMap<String,String> input) throws IOException{
		
		//calling action method 
		
				ProductCatalogue pG = lP.loginApplication(input.get("email"), input.get("password"));
				
				List<WebElement> products = pG.getProductList();
				pG.addProductToCart(input.get("prodName"));
				CartPage cP = pG.goToCart();
				boolean cartProd = cP.getCartProductByName(input.get("prodName"));
				Assert.assertTrue(cartProd); //validations cannot be included in page object files
				CheckoutPage checkoutPage = cP.clickCheckOut();
				checkoutPage.selectCountry("india");
				ConfirmationPage cFPage = checkoutPage.submitOrder();
				String confirmMsg = cFPage.verifyConfirmationMsg();
				Assert.assertTrue(confirmMsg.equalsIgnoreCase("Thankyou for the order."));
				
		
	
	}

		//verify if same order is present in order section
@Test(dependsOnMethods={"standAlone"})
public void orderHistory() {
	String productName = "ZARA COAT 3";
	ProductCatalogue pG = lP.loginApplication("john2025@gmail.com", "William@123");
	OrderPage oP = pG.goToOrderPage();
	Assert.assertTrue(oP.VerifyOrder(productName));
}

@DataProvider
public Object[][] getData() throws IOException {
	/*
	HashMap<String,String> map = new HashMap<String,String>();
	map.put("email", "john2025@gmail.com");
	map.put("password", "William@123");
	map.put("prodName", "ZARA COAT 3");
	
	HashMap<String,String> map1 = new HashMap<String,String>();
	map1.put("email", "shetty2025@gmail.com");
	map1.put("password", "Iamking@0909");
	map1.put("prodName", "ADIDAS ORIGINAL");
	*/
	List<HashMap<String,String>> data = getJsonDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\rahulshettyacademy\\data\\PurchaseOrder.json");
	return new Object[][] { {data.get(0)} , {data.get(1)}};
}

}
		
		
		
		
		

		
	


