package PomCode;

import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


import ReUsableClasses.AbstractMethods;

public class checkoutPage extends AbstractMethods {

	WebDriver driver;
	
	public checkoutPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css=".cartSection h3")
	List<WebElement> cartProducts;
	
	@FindBy(css=".totalRow button")
	WebElement buttonCheckout;
	
    public boolean checkoutValidation(String productName) {
		
    	  boolean match = cartProducts.stream().anyMatch(cartProduct->cartProduct.getText().equalsIgnoreCase(productName)); 
          return match;  
	}
    
    public paymentPage goTocheckout() {
    	buttonCheckout.click();
    	 paymentPage paymentpage = new paymentPage(driver);
    	 return paymentpage;
    }
	
}
