package PomCode;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ReUsableClasses.AbstractMethods;

public class OrderCheckPage extends AbstractMethods{
	
	WebDriver driver;

	public OrderCheckPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//tr/td[2]")
	List<WebElement> productNames;

	public boolean VerifyOrderDisplay(String productName) {
		
		boolean match = productNames.stream().anyMatch(product->product.getText().equalsIgnoreCase(productName)); 
        return match;  
	}
	
	
}
