package PomCode;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ReUsableClasses.AbstractMethods;

public class LandingPage extends AbstractMethods{
	
		WebDriver driver;

	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	

	 @FindBy(id = "userEmail")
	    WebElement email;
	 
	 @FindBy(id="userPassword")
	 WebElement pass;
	 
	 @FindBy(id="login")
	 WebElement submit;
	 
	 @FindBy(css="[class*='flyInOut']")
	 WebElement ErrorMessage;
	 
	
     public ProductCatalog loginApp(String emailID,String password) {
	
    	 email.sendKeys(emailID);
    	 pass.sendKeys(password);
    	 submit.click();
    	 ProductCatalog productCatalog = new ProductCatalog(driver);
    	 return productCatalog;
     }
     
     public String ErrorTextMessage() {
    	 
    	WaitForWebElementToAppear(ErrorMessage);
    	return ErrorMessage.getText();
    
     }
     
     public void goTo() {
    	 driver.get("https://rahulshettyacademy.com/client");
     }
	
	
}
