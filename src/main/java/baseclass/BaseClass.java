package baseclass;

import java.time.Duration;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseClass {
	
	protected WebDriver driver ;
	protected Logger logger = Logger.getLogger(BaseClass.class);

	//Initializing the browser and opening the url
	@BeforeClass
	public  void setup() {
		
		logger.info("****starting the test*****");
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		driver.get("https://webapps.tekstac.com/TicketBooking/HotelBooking.html");
	}
 
	
	//closing the browser
	@AfterClass
	public void tearDown() {
		logger.info("****closing the test*****");
		driver.quit();
	}
}
