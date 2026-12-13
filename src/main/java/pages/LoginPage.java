package pages;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class LoginPage {
	private WebDriver driver;
    private WebDriverWait wait;

    // Constructor
    public LoginPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Locators

   // @FindBy(xpath = "//span[normalize-space()='Login']']")
    //private WebElement Login;

    @FindBy(xpath = "//input[@id='email']")
    private WebElement emailfield;

    @FindBy(xpath = "//input[@id='password']")
    private WebElement passwordfield;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement LoginBtn;
    
    @FindBy(xpath = "//span[@class='title text-black text-md']")
    private WebElement successMessage;
    
    @FindBy(xpath = "//span[@class='title text-black text-md']")
    private WebElement messageValidity;
    
    // Login Process
    public void LoginProccess(String email,String password) {

        /*1. Click Registration
        wait.until(ExpectedConditions.elementToBeClickable(registration))
            .click();
        registration.click();
        namefield.sendKeys("Testone");*/

        // Enter Email
        wait.until(ExpectedConditions.visibilityOf(emailfield))
            .sendKeys(email);
          // test23@gmail.com

        // Enter Password
        wait.until(ExpectedConditions.visibilityOf(passwordfield))
            .sendKeys(password);

        
        // Scroll Submit Button to Center
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
            "arguments[0].scrollIntoView({block:'center', inline:'center'});",
            LoginBtn
        );

        // Wait until button is visible
        wait.until(ExpectedConditions.visibilityOf(LoginBtn));

        // Wait until button is enabled
        wait.until(ExpectedConditions.elementToBeClickable(LoginBtn));

        // Small wait for page layout to settle
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } 

        // Click Submit Button
       LoginBtn.click();
           
    }
    
 // Get Login Success Message
    public String getSuccessMessage() {

        return wait.until(
            ExpectedConditions.visibilityOf(successMessage)
        ).getText();

    }


    // Login Success Assertion
    public void verifyLoginSuccess() {

        String actualMessage = getSuccessMessage();

        String expectedMessage = "Login Successful";

        Assert.assertEquals(
            actualMessage,
            expectedMessage,
            "Login failed! Success message does not match."
        );

        System.out.println("Login Successful! Assertion passed.");

    }
 // Login Process 
    public void LoginProccesswithvalidemailinvalidpass(String email,String invalidPassword) {

        /*1. Click Registration
        wait.until(ExpectedConditions.elementToBeClickable(registration))
            .click();
        registration.click();
        namefield.sendKeys("Testone");*/

        // Enter Email
        wait.until(ExpectedConditions.visibilityOf(emailfield))
            .sendKeys(email);
          // test23@gmail.com

        // Enter Password
        wait.until(ExpectedConditions.visibilityOf(passwordfield))
            .sendKeys(invalidPassword);

        
        // Scroll Submit Button to Center
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
            "arguments[0].scrollIntoView({block:'center', inline:'center'});",
            LoginBtn
        );

        // Wait until button is visible
        wait.until(ExpectedConditions.visibilityOf(LoginBtn));

        // Wait until button is enabled
        wait.until(ExpectedConditions.elementToBeClickable(LoginBtn));

        // Small wait for page layout to settle
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } 

        // Click Submit Button
       LoginBtn.click();
           
    }
    
 // Get Login Success Message
    public String getMessageValidation() {

        return wait.until(
            ExpectedConditions.visibilityOf(messageValidity)
        ).getText();

    }


    // Login Success Assertion
    public void verifyLoginProccesswithvalidemailinvalidpass() {

        String actualMessage = getSuccessMessage();

        String expectedMessage = "Your password is invalid!";

        Assert.assertEquals(
            actualMessage,
            expectedMessage,
            "Login failed!Message validity does not match."
        );

        System.out.println("Your password is invalid! Assertion passed.");

    }

 // Login Process with invalid email and pass
    public void LoginProccesswithInvalidemailValidpass(String invalidEmail,String invalidPassword) {

        /*1. Click Registration
        wait.until(ExpectedConditions.elementToBeClickable(registration))
            .click();
        registration.click();
        namefield.sendKeys("Testone");*/

        // Enter Email
        wait.until(ExpectedConditions.visibilityOf(emailfield))
            .sendKeys(invalidEmail);
          // test23@gmail.com

        // Enter Password
        wait.until(ExpectedConditions.visibilityOf(passwordfield))
            .sendKeys(invalidPassword);

        
        // Scroll Submit Button to Center
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
            "arguments[0].scrollIntoView({block:'center', inline:'center'});",
            LoginBtn
        );

        // Wait until button is visible
        wait.until(ExpectedConditions.visibilityOf(LoginBtn));

        // Wait until button is enabled
        wait.until(ExpectedConditions.elementToBeClickable(LoginBtn));

        // Small wait for page layout to settle
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } 

        // Click Submit Button
       LoginBtn.click();
           
    }
    
 // Get Login Success Message
    public String getSuccessMessageValidation1() {

        return wait.until(
            ExpectedConditions.visibilityOf(successMessage)
        ).getText();

    }


    // Login Success Assertion
    public void verifyLoginProccesswithInvalidemailValidpass() {

        String actualMessage = getSuccessMessage();

        String expectedMessage = "Your email and password both are invalid!";

        Assert.assertEquals(
            actualMessage,
            expectedMessage,
            "Login failed! Validation message does not match."
        );

        System.out.println("Your email and password both are invalid! Assertion passed.");

    }



}
