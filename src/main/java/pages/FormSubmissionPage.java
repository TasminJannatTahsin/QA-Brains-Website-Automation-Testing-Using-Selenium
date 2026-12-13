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

public class FormSubmissionPage {

	private WebDriver driver;
    private WebDriverWait wait;

    // Constructor
    public FormSubmissionPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Locators

    @FindBy(xpath = "//span[normalize-space()='Form Submission']")
    private WebElement formSubmission;

    @FindBy(xpath = "//input[@id='name']")
    private WebElement namefield;

    @FindBy(xpath = "//input[@id='email']")
    private WebElement emailfield;

    @FindBy(xpath = "//input[@id='contact']")
    private WebElement contactNm;

    @FindBy(xpath = "//input[@id='date']")
    private WebElement date;

    @FindBy(xpath = "//input[@id='file']")
    private WebElement uploadFile;
    
    @FindBy(xpath = "//label[@for='Green']")
    private WebElement selectColor;
    
    @FindBy(xpath = "//label[@for='Pasta']")
    private WebElement selectFood;
    
    @FindBy(xpath = "//select[@id='country']")
    private WebElement Country;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement submitBtn;

    @FindBy(xpath = "//span[@class='title text-black text-md']")
    private WebElement successMessage;
    
    // formSubmission Process
    public void FormSubmissionProccess() {

        // 1. Click formSubmission
        wait.until(ExpectedConditions.elementToBeClickable(formSubmission))
            .click();
        //formSubmission.click();
        //namefield.sendKeys("Testone");

        // 2. Enter Name
        wait.until(ExpectedConditions.visibilityOf(namefield))
            .sendKeys("Tahsin");
        
       // 3. Enter Email
        wait.until(ExpectedConditions.visibilityOf(emailfield))
            .sendKeys("test23@gmail.com");

        // 4.  Contact number
        wait.until(ExpectedConditions.visibilityOf(contactNm))
        .sendKeys("01645966568");
     
        //5. Date
        wait.until(ExpectedConditions.visibilityOf(date))
        .sendKeys("12/09/2026");
        
       // 6. Upload file
        wait.until(ExpectedConditions.visibilityOf(uploadFile))
        .sendKeys("C:\\Users\\user\\OneDrive\\Pictures\\Screenshots\\test.png");
        
     // 7. Select Color

        JavascriptExecutor js1 = (JavascriptExecutor) driver;

        js1.executeScript(
            "arguments[0].scrollIntoView({block:'center'});",
            selectColor
        );

        wait.until(ExpectedConditions.visibilityOf(selectColor));

        wait.until(ExpectedConditions.elementToBeClickable(selectColor))
            .click();
        
     // 7. Select food

        JavascriptExecutor js2 = (JavascriptExecutor) driver;

        js2.executeScript(
            "arguments[0].scrollIntoView({block:'center'});",
            selectFood
        );

        wait.until(ExpectedConditions.visibilityOf(selectFood));

        wait.until(ExpectedConditions.elementToBeClickable(selectFood))
            .click();
        
        //9.country
        wait.until(ExpectedConditions.visibilityOf(Country));
        Select country = new Select(Country);
        country.selectByVisibleText("Bangladesh");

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
    
 // Get formSubmission Success Message
    public String getSuccessMessage() {

        return wait.until(
            ExpectedConditions.visibilityOf(successMessage)
        ).getText();

    }


    // formSubmission Success Assertion
    public void verifyFormSubmissionSuccess() {

        String actualMessage = getSuccessMessage();

        String expectedMessage = "Form submit successfully.";

        Assert.assertEquals(
            actualMessage,
            expectedMessage,
            "Form Submission failed! Success message does not match."
        );

        System.out.println("Form submit successfully.Assertion passed.");

    }

}
