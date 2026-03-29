package PomCode;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ReUsableClasses.AbstractMethods;

public class paymentPage extends AbstractMethods{
	
	WebDriver driver;
	
	public paymentPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);	
	}
	
	@FindBy(css="*[placeholder='Select Country']")
	WebElement country;
	
	@FindBy(xpath="//button[contains(@class,'ta-item')][2]")
	WebElement clickDropdown;
	
	@FindBy(css=".action__submit")
	WebElement placeOrder;
	
	By countryClick = By.cssSelector(".ta-results");
	By ele = By.cssSelector(".ng-animating");
	
	
	public orderConfirmationPage SelectCountry() throws InterruptedException {
		ActionClass(country);
		WaitToElementAppear(countryClick);
		WaitToElementDisappear(ele);
		clickDropdown.click(); 
		placeOrder.click();
		orderConfirmationPage orderconfirmationpage = new orderConfirmationPage(driver);
		return orderconfirmationpage;
		
	}

}
