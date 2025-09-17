package rahulshettyacademy.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent {
	WebDriver driver;
	
	//Creating constructor to have knowledge of 'driver' we are using in 'StandAloneTest' class
	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this); //this will give knowledge of 'driver' to '@FindBy' means it will initialize all the elements and when initializing it needs driver
	}
	
	//WebElement userEmail = driver.findElement(By.id("userEmail"));
	//Converting that element to 'Page Factory' design pattern
	@FindBy(id="userEmail")
	WebElement userEmail;
	
	@FindBy(id="userPassword")
	WebElement password;
	
	@FindBy(id="login")
	WebElement submitButton;
	
	@FindBy(css="[class*='flyInOut']")
	WebElement errorMsg;
	
	//Implementing Action methods
	public ProductCatalogue loginApplication(String email,String pass) {
		userEmail.sendKeys(email);
		password.sendKeys(pass);
		submitButton.click();
		ProductCatalogue pG = new ProductCatalogue(driver); //as after submit it will go to product catalogue page so we created its object here only
		return pG;
	}
	
	public void goTo() {
		driver.get("https://rahulshettyacademy.com/client");
	}
	
	public String getErrorMsg() {
		waitForWebElementToAppear(errorMsg);
		return errorMsg.getText();
	}
	

}
