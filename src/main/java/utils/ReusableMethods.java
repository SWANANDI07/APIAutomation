package utils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.google.common.io.Files;

public class ReusableMethods {
	
	WebDriver driver;
	public ReusableMethods(WebDriver driver) {
		this.driver = driver;
	}
	
	//to click on the element
	public void click(WebElement element) {
		try {
			element.click();
		}catch(Exception e) {
			System.out.println("Issue in click"+e);
		}
		
	}
	
	//to pass input to the element
	public void input(WebElement element,String data) {
		element.clear();
		element.sendKeys(data);
	}
	
	//Retrieve the text from the element
	public String getText(WebElement element) {
		return element.getText();
	}
	
	//handle the select functionality
	public void handleSelect(WebElement element,String way,String data) {
		Select sel = new Select(element);
		if(way.equalsIgnoreCase("index")) {
			int d = Integer.parseInt(data);
			sel.selectByIndex(d);
		}else if(way.equalsIgnoreCase("value")) {
			sel.selectByValue(data);
		}if(way.equalsIgnoreCase("visible")) {
			 	sel.selectByVisibleText(data);
		}
	} 
	
	//it will capture the screenshot
	public String captureScreenShot(String name) {
		String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
		TakesScreenshot ts = (TakesScreenshot) driver;
		File f = ts.getScreenshotAs(OutputType.FILE);
		
		String filename ="screenshots//"+name+"_"+timestamp+"_"+".png";
		File newfile = new File(filename);
		
		try {
			Files.copy(f, newfile);
			return newfile.getAbsolutePath();
		}catch(Exception e) {
			System.out.println("ScreenShot error"+e.getMessage());
			return " ";
		}
	
	}
}
