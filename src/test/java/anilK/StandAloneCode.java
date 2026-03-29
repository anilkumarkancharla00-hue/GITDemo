package anilK;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import PomCode.OrderCheckPage;
import PomCode.ProductCatalog;
import PomCode.checkoutPage;
import PomCode.orderConfirmationPage;
import PomCode.paymentPage;
import TestComponents.BaseTest;

public class StandAloneCode extends BaseTest{
	
       // String productName = "ZARA COAT 3";

	    @Test(dataProvider = "getData",groups= {"purchase"})
	    public void submitOrder(HashMap<String,String> input) throws IOException, InterruptedException {	    	
		ProductCatalog productCatalog = landingPage.loginApp(input.get("email"),input.get("password"));
	    List<WebElement> products =	productCatalog.getProductList();
	    productCatalog.addproductToCart(input.get("product"));
	    checkoutPage checkoutpage =  productCatalog.goTocart();
	    boolean match =  checkoutpage.checkoutValidation(input.get("product"));
	    Assert.assertTrue(match);
	    paymentPage paymentpage = checkoutpage.goTocheckout();  
	    orderConfirmationPage orderconfirmationpage = paymentpage.SelectCountry();                             
	    String confirmMessage =   orderconfirmationpage.OrderValidation();	
        Assert.assertEquals(confirmMessage,"THANKYOU FOR THE ORDER."); 
        }
	    
	    	    
	    @Test(dependsOnMethods= {"submitOrder"},dataProvider = "getData",groups= {"purchase"})
	    public void OrderHistoryTest(HashMap<String,String> input2) {	    
	    	ProductCatalog productCatalog = landingPage.loginApp(input2.get("email"),input2.get("password"));	    
	    	OrderCheckPage orderCheckPage =	productCatalog.OrdersPage();
	    	Assert.assertTrue(orderCheckPage.VerifyOrderDisplay(input2.get("product")));
	    	}
	    
	    
	    // @DataProvider
	   // public Object[][] getData() {
	    	
	  //  return new Object[][] {{"NarayanaKan@gmail.com","Satya@2000","ZARA COAT 3"},{"rahulshetty@gmail.com","Iamking@000","ADIDAS ORIGINAL"}};
	    	 
	  //  }
	    
	    
	    @DataProvider
	    public Object[][] getData() {
	    	HashMap<String,String> map = new HashMap<String,String>();
	    	map.put("email", "NarayanaKan@gmail.com");
	    	map.put("password", "Satya@2000");
	    	map.put("product", "ZARA COAT 3");
	    	
	    	HashMap<String,String> map1 = new HashMap<String,String>();
	    	map1.put("email", "NarayanaKan@gmail.com");
	    	map1.put("password", "Satya@2000");
	    	map1.put("product", "ADIDAS ORIGINAL");
	    	
	    	return new Object[][] {{map},{map1}};
	    	
	    }
	    
	   
	    
	    
	    
	    
        }