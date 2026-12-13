package Test;

import org.testng.annotations.Test;

import base.Base;
import pages.ForgotPassword;

public class ForgotPasswordTest extends Base{
	@Test
    public void ForgotpassTest() throws InterruptedException {

		ForgotPassword Forgotpass= new ForgotPassword(driver);

		Forgotpass.ForgotPasswordProccess(dataProp.getProperty("email"));
        Thread.sleep(3000);
        
      // Verify Reset Password Success
        Forgotpass.verifyResetPasswordSuccess();

        // Wait before closing browser
        Thread.sleep(5000);

    }

}


