package TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.*;


import PomCode.LandingPage;

public class BaseTest {
	public WebDriver driver;
	public LandingPage landingPage;

	public WebDriver intializeDriver() throws IOException {
		
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"//src//main//java//resources//GlobalData.properties");
		prop.load(fis);
		
		//For maven to jenkins we have used this pattern
		String browserName = System.getProperty("browser")!=null ? System.getProperty("browser") : prop.getProperty("browser");
		
		// String browserName = prop.getProperty("browser");
		
		if(browserName.contains("chrome")) {
		driver = new ChromeDriver();
		
		//To run tests in headless mode below is the modification.
		//  if(browserName.contains("chrome")) {
		//	ChromeOptions options = new ChromeOptions();
		//  if(browserName.contains("headless")){
		//  options.addArguments("headless");
		//  }
		//driver = new ChromeDriver(options);
		// driver.manage().window().setSize(new Dimension(1440,900)); -> To run tests in full screen mode.
		
	    }
		
		else if(browserName.equalsIgnoreCase("edge"))
		{
		 driver = new EdgeDriver();
	    }
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		return driver;
	}
	
	 public String getScreenshot(String testCaseName,WebDriver driver) throws IOException {
	    	
	    	TakesScreenshot ts = (TakesScreenshot) driver;
	    	File source = ts.getScreenshotAs(OutputType.FILE);
	    	String filePath = System.getProperty("user.dir") + "//reports//" + testCaseName + ".png";
	    	File destination = new File(filePath);
	    	FileUtils.copyFile(source, destination);
	    	return filePath;
	    	
	    }
	
	@BeforeMethod(alwaysRun=true)
	public LandingPage launchApplication() throws IOException {
		driver = intializeDriver();
	    landingPage = new LandingPage(driver);
		landingPage.goTo();
		return landingPage;
	}
	
	@AfterMethod(alwaysRun=true)
	public void close() {
		driver.quit();
	}
}
