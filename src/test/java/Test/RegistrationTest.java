
package Test;

import org.testng.annotations.Test;

import base.Base;
import pages.RegistrationPage;

public class RegistrationTest extends Base {

    @Test
    public void registrationTest() throws InterruptedException {

        RegistrationPage registrationPage= new RegistrationPage(driver);

        registrationPage.RegistrationAllProccess();
        Thread.sleep(3000);
        
     // Verify Registration Success
        registrationPage.verifyRegistrationSuccess();

        // Wait before closing browser
        Thread.sleep(5000);

    }
}

