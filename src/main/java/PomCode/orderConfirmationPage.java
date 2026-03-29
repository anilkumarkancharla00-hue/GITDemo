package PomCode;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


import ReUsableClasses.AbstractMethods;

public class orderConfirmationPage extends AbstractMethods {
	

	WebDriver driver;
	
	public orderConfirmationPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css = ".hero-primary")
	WebElement orderText;
	
	By orderConfirmationHeading = By.cssSelector(".hero-primary");
	
	public String OrderValidation() {
		
		WaitToElementAppear(orderConfirmationHeading);

		 return orderText.getText();
	
	}

}
