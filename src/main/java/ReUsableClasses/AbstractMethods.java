package ReUsableClasses;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import PomCode.OrderCheckPage;
import PomCode.checkoutPage;

public class AbstractMethods {
	WebDriver driver;
	String Country = "india";
	
	
	@FindBy(css="[routerlink*='cart']")
	WebElement cartHeader;
	
	@FindBy(xpath="//*[@routerlink='/dashboard/myorders']")
	WebElement MyOrdersClick;
	
	By spinner = By.cssSelector(".ngx-spinner-overlay");
	
	public AbstractMethods(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	public void WaitToElementAppear(By FindBy) {

	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    wait.until(ExpectedConditions.visibilityOfElementLocated(FindBy));
	}
	
	public void WaitToElementDisappear(By FindBy){
        
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 wait.until(ExpectedConditions.invisibilityOfElementLocated(FindBy));
		
		}
	
	public void WaitForWebElementToAppear(WebElement FindBy) {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 wait.until(ExpectedConditions.visibilityOf(FindBy));
	}
	
    public void WaitForElementToBeClickable(WebElement FindBy) {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 wait.until(ExpectedConditions.visibilityOf(FindBy));
	}
	
    
    public OrderCheckPage OrdersPage() {
    	MyOrdersClick.click();
    	OrderCheckPage ordercheckPage = new OrderCheckPage(driver);
    	return ordercheckPage;
    	
    }
    
   

	
	public checkoutPage goTocart() {
		
		WaitToElementDisappear(spinner);          // wait overlay gone
        WaitForElementToBeClickable(cartHeader);
		 cartHeader.click();
		 checkoutPage checkoutpage = new checkoutPage(driver);
		 return checkoutpage;
	}
	
	
	public void ActionClass(WebElement ele) {

		 Actions a = new Actions(driver);
	     a.sendKeys(ele,Country).build().perform();
		
	}
}
