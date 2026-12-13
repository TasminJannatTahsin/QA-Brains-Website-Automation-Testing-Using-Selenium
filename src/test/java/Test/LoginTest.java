package Test;

import org.testng.annotations.Test;

import base.Base;
import pages.LoginPage;

public class LoginTest extends Base{
	@Test(priority=1)
    public void loginTest() throws InterruptedException {

		LoginPage loginPage= new LoginPage(driver);

		loginPage.LoginProccess(dataProp.getProperty("email"),dataProp.getProperty("password"));
        Thread.sleep(3000);
        
     // Verify Registration Success
        loginPage.verifyLoginSuccess();

        // Wait before closing browser
        Thread.sleep(5000);

    }
	
	@Test(priority=2)
    public void invalidloginTest() throws InterruptedException {

		LoginPage loginPage= new LoginPage(driver);

		loginPage.LoginProccesswithvalidemailinvalidpass(dataProp.getProperty("email"),dataProp.getProperty("invalidPassword"));
        Thread.sleep(3000);
        
     // Verify Registration Success
        loginPage.verifyLoginProccesswithvalidemailinvalidpass();

        // Wait before closing browser
        Thread.sleep(5000);

    }
	
	@Test(priority=3)
    public void invalidloginTest1() throws InterruptedException {

		LoginPage loginPage= new LoginPage(driver);

		loginPage.LoginProccesswithInvalidemailValidpass(dataProp.getProperty("invalidEmail"),dataProp.getProperty("invalidPassword"));
        Thread.sleep(3000);
        
     // Verify Registration Success
        loginPage.verifyLoginProccesswithInvalidemailValidpass();

        // Wait before closing browser
        Thread.sleep(5000);

    }

}
