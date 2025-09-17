package rahulshettyacademy.pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class CartPage extends AbstractComponent {
	WebDriver driver;
	
	@FindBy(css=".totalRow button")
	WebElement checkoutEle;
	
	@FindBy(css=".cartSection h3")
	List<WebElement> cartProducts;

	public CartPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
	}
	
	public List<WebElement> getCartProductList() {
		return cartProducts;
	}
	
    public boolean getCartProductByName(String productName) {
		
		boolean cartProd = getCartProductList().stream().anyMatch(cartProduct->cartProduct.getText().equals(productName));
		System.out.println(cartProd);
		return cartProd;
	}
    
    public CheckoutPage clickCheckOut() {
    	checkoutEle.click();
    	return new CheckoutPage(driver);
    }

}
