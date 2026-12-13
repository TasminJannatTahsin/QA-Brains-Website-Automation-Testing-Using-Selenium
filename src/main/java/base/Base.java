
package base;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class Base {

    protected WebDriver driver;

    protected String url = "https://practice.qabrains.com/";
    
    protected Properties dataProp;

    @BeforeMethod
    public void setUp() {
    	dataProp = new Properties();
    	File datafile = new File(System.getProperty("user.dir")+"\\src\\main\\java\\QABrains\\TestDataProperties");
    	try {
            FileInputStream fis = new FileInputStream(datafile);

            dataProp.load(fis);

            fis.close();

            System.out.println("Test data loaded successfully!");

        } catch (IOException e) {
            e.printStackTrace();
        }
    	
        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get(url);
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
        	
            driver.quit();
        }
   }
    public String captureScreenshot(String testName) {
		File srcScreenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		String folderPath = "C:\\Users\\user\\OneDrive\\Desktop\\Eclipse\\QABrainsWebsite\\Screenshot";
		String destinationPath = folderPath + testName + ".png";
		try {
			File screenshotFolder = new File(folderPath);
			if (!screenshotFolder.exists()) {
				screenshotFolder.mkdirs();
			}
			FileHandler.copy(srcScreenshot, new File(destinationPath));
			System.out.println("Screenshot saved: " + destinationPath);
		} catch (IOException e) {
			e.printStackTrace();
		}
		return destinationPath;
	}

}

