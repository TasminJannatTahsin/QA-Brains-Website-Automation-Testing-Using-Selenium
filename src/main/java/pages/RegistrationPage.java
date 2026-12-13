

package pages;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;


public class RegistrationPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Constructor
    public RegistrationPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Locators

    @FindBy(xpath = "//span[normalize-space()='Registration']")
    private WebElement registration;

    @FindBy(xpath = "//input[@id='name']")
    private WebElement namefield;

    @FindBy(xpath = "//select[@id='country']")
    private WebElement countryfield;

    @FindBy(xpath = "//select[@id='account']")
    private WebElement accountfield;

    @FindBy(xpath = "//input[@id='email']")
    private WebElement emailfield;

    @FindBy(xpath = "//input[@id='password']")
    private WebElement passwordfield;

    @FindBy(xpath = "//input[@id='confirm_password']")
    private WebElement confirmPasswordfield;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement submitBtn;

   // @FindBy(xpath = "//a[normalize-space()='Privacy Policy']")
    //private WebElement privacyPolicy;
    
    @FindBy(xpath = "//span[@class='title text-black text-md']")
    private WebElement successMessage;
    
    // Registration Process
    public void RegistrationAllProccess() {

        // 1. Click Registration
        wait.until(ExpectedConditions.elementToBeClickable(registration))
            .click();
        //registration.click();
        //namefield.sendKeys("Testone");

        // 2. Enter Name
        wait.until(ExpectedConditions.visibilityOf(namefield))
            .sendKeys("TestOne");


        // 3. Select Country
        wait.until(ExpectedConditions.visibilityOf(countryfield));

        Select country = new Select(countryfield);

        country.selectByVisibleText("Bangladesh");


        // 4. Select Account Type
        wait.until(ExpectedConditions.visibilityOf(accountfield));

        Select accountType = new Select(accountfield);

        accountType.selectByVisibleText("Engineer");


        // 5. Enter Email
        wait.until(ExpectedConditions.visibilityOf(emailfield))
            .sendKeys("test23@gmail.com");


        // 6. Enter Password
        wait.until(ExpectedConditions.visibilityOf(passwordfield))
            .sendKeys("password123");


        // 7. Confirm Password
        wait.until(ExpectedConditions.visibilityOf(confirmPasswordfield))
            .sendKeys("password123");


     // Scroll Submit Button to Center
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
            "arguments[0].scrollIntoView({block:'center', inline:'center'});",
            submitBtn
        );

        // Wait until button is visible
        wait.until(ExpectedConditions.visibilityOf(submitBtn));

        // Wait until button is enabled
        wait.until(ExpectedConditions.elementToBeClickable(submitBtn));

        // Small wait for page layout to settle
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Click Submit Button
        submitBtn.click();
           
    }
    
 // Get Registration Success Message
    public String getSuccessMessage() {

        return wait.until(
            ExpectedConditions.visibilityOf(successMessage)
        ).getText();

    }


    // Registration Success Assertion
    public void verifyRegistrationSuccess() {

        String actualMessage = getSuccessMessage();

        String expectedMessage = "Registration Successful";

        Assert.assertEquals(
            actualMessage,
            expectedMessage,
            "Registration failed! Success message does not match."
        );

        System.out.println("Registration successful! Assertion passed.");

    }

}


