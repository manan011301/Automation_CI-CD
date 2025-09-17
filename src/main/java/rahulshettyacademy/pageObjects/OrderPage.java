package rahulshettyacademy.pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class OrderPage extends AbstractComponent {
	WebDriver driver;
	
	@FindBy(css=".totalRow button")
	WebElement checkoutEle;
	
	@FindBy(css="tr td:nth-child(3)")
	List<WebElement> productNames;

	public OrderPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
	}
	
	
	
    public boolean VerifyOrder(String productName) {
		
		boolean match = productNames.stream().anyMatch(cartProduct->cartProduct.getText().equals(productName));
		System.out.println(match);
		return match;
	}
    
   
}
