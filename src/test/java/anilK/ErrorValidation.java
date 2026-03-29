package anilK;
import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import PomCode.ProductCatalog;
import PomCode.checkoutPage;
import TestComponents.BaseTest;


public class ErrorValidation extends BaseTest {
	
	@Test(groups= {"ErrorHandling"}, retryAnalyzer = RetryAnalyzer.class)
	public void LoginErrorValidationCheck() throws IOException, InterruptedException{
	
		landingPage.loginApp("NarayanaKan@gmail.coms","Satya@2000");
	    Assert.assertEquals("Incorrect email r password.", landingPage.ErrorTextMessage());	
	}
	
	@Test
	public void ProductCartErrorValidation() throws IOException, InterruptedException{
	
	String productName = "ZARA COAT 3";
	ProductCatalog productCatalog = landingPage.loginApp("NarayanaKan@gmail.com","Satya@2000");
    List<WebElement> products =	productCatalog.getProductList();
    productCatalog.addproductToCart(productName);
    checkoutPage checkoutpage =  productCatalog.goTocart();
    boolean match =  checkoutpage.checkoutValidation("ZARA COAT 33");
    Assert.assertFalse(match);
     
}
}

