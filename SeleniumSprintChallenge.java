package Evalution;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class SeleniumSprintChallange {
	WebDriver driver;
	@BeforeMethod
     void setup() {
    	 driver = new ChromeDriver();
    	 driver.get("https://demoqa.com/");
    	 driver.manage().window().maximize();
    	 
     }
	@Test(priority=1)
	void FormsandElement() {
		// Navigate to element
		
		WebElement Element = driver.findElement(By.xpath("//div[@xpath='1']"));
		
		Element.click();
		
		WebElement TextBox = driver.findElement(By.id("item-0"));
		
		TextBox.click();
		// fill the form 
		
		driver.findElement(By.id("userName")).sendKeys("Keval Rathod");
		driver.findElement(By.id("userEmail")).sendKeys("rathodkeval70901@gmail.com");
		driver.findElement(By.id("currentAddress")).sendKeys("Rakot,Gujarat,India");
		driver.findElement(By.id("permanentAddress")).sendKeys("Rajkot,Gujarat,India");
		
		// click submit 
		driver.findElement(By.id("submit")).click();
		
		
		
		// navigate to radio button 
		
		driver.findElement(By.id("item-2")).click();
		
		driver.findElement(By.xpath("input[@for='impressiveRadio']")).click();
		
		System.out.println(driver.getTitle().equals("impressive"));
		
		
		
		
	}
	
	void HadnlingDynamicWidget() {
		
		driver.findElement(By.xpath("div[@class='header-text']")).click();
		
		driver.findElement(By.id("item-8")).click();
		
		// dropdown
		
		WebElement dropdown = driver.findElement(By.xpath("//svg[@class='css-19bqh2r']"));
		
		Select drp = new Select(dropdown);
		
		drp.selectByContainsVisibleText("Group 1, option 1");
		
		
		WebElement dropdown2 = driver.findElement(By.xpath("//div[@class='css-1hwfws3']"));
		
		Select drp1 = new Select(dropdown2);
		
		drp1.selectByContainsVisibleText("Dr");
		
		
		// Datepicker 
		
		driver.findElement(By.id("item-2")).click();
		
		driver.findElement(By.id("datePickerMonthYearInput")).sendKeys("10/02/2025");
		
		
		
	}
	
	void WindowAlertHandel() {
		
		driver.findElement(By.xpath("//div[@class='header-text']")).click();
		
		driver.findElement(By.linkText("Alerts")).click();
		
		
	WebElement Alertss = driver.findElement(By.id("alertButton"));
	
	Alerts alt = driver.switchTo().alert();
	
	alt.accpet();
	
	
	
	
		
	}
	
	
void teardown() {
	
	
	
	
	
	driver.quit();
	
}

}
