package Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class QaBrainsRegistrationflow {
	
	@Test
	public void QabrainsRegistrationFlow() throws InterruptedException {
		
	
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	 
	//driver.navigate().to("https://practice.qabrains.com/buttons");
	driver.get("https://practice.qabrains.com/");
	
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[normalize-space()='Registration']"))).click();
	
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='name']"))).sendKeys("Testone");
    Select country = new Select(driver.findElement(By.xpath("//select[@id='country']")));
    country.selectByVisibleText("Bangladesh");
    
    Select accountType = new Select(driver.findElement(By.xpath("//select[@id='account']")));
    accountType.selectByVisibleText("Engineer");
    
    driver.findElement(By.xpath("//input[@id='email']")).sendKeys("test23@gmail.com");
    driver.findElement(By.xpath("//input[@id='password']")).sendKeys("password123");
    driver.findElement(By.xpath("//input[@id='confirm_password']")).sendKeys("password123");
    
   
  /*  JavascriptExecutor js = (JavascriptExecutor)driver;
	js.executeScript("arguments[0].scrollIntoView();", 
			driver.findElement(By.xpath("//a[normalize-space()='Privacy Policy']")));
	
	driver.findElement(By.xpath("//button[@type='submit']")).click();*/
    
    WebElement submitButton = driver.findElement(By.xpath("//button[@type='submit']"));

    	JavascriptExecutor js = (JavascriptExecutor) driver;

    	// Scroll button to the center of the screen
    	js.executeScript("arguments[0].scrollIntoView({block:'center'});", submitButton);

    	Thread.sleep(1000);

    	// Wait until clickable
    	wait.until(ExpectedConditions.elementToBeClickable(submitButton));

    	// Normal click
    	submitButton.click();
    	
	Thread.sleep(3000);
   driver.quit();
    }

}	
//this class is extra and not need for testing registration page,