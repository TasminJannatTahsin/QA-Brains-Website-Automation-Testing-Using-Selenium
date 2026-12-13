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

public class ForgotPassword {
	private WebDriver driver;
    private WebDriverWait wait;

    // Constructor
    public ForgotPassword(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Locators

    @FindBy(xpath = "//span[normalize-space()='Forgot Password']")
    private WebElement forgotPassword;

    @FindBy(xpath = "//input[@id='email']")
    private WebElement emailfld;
    
    @FindBy(xpath = "//button[@type='submit']")
    private WebElement resetPasswordBtn;
    
    @FindBy(xpath = "//span[@class='title text-black text-md']")
    private WebElement successMessage;
    
    // forgot password all Process
    public void ForgotPasswordProccess(String email) {

        // 1. Click formSubmission
        wait.until(ExpectedConditions.elementToBeClickable(forgotPassword))
            .click();
       
       // 3. Enter Email
        wait.until(ExpectedConditions.visibilityOf(emailfld))
        .sendKeys(email);
        

     // Scroll Submit Button to Center
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
           "arguments[0].scrollIntoView({block:'center', inline:'center'});",
            resetPasswordBtn
        );

        // Wait until button is visible
        wait.until(ExpectedConditions.visibilityOf(resetPasswordBtn));

        // Wait until button is enabled
        wait.until(ExpectedConditions.elementToBeClickable(resetPasswordBtn));

        // Small wait for page layout to settle
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Click Submit Button
        resetPasswordBtn.click();
           
    }
    
 // Get reset Password Success Message
    public String getSuccessMessage() {

        return wait.until(
            ExpectedConditions.visibilityOf(successMessage)
        ).getText();

    }


    // reset Password Success Assertion
    public void verifyResetPasswordSuccess() {

        String actualMessage = getSuccessMessage();

        String expectedMessage = "Password is reset successfully.";

        Assert.assertEquals(
            actualMessage,
            expectedMessage,
            "Reset Password failed! Success message does not match."
        );

        System.out.println("Password is reset successfully.Assertion passed.");

    }

}


