package Test;

import org.testng.annotations.Test;
import base.Base;
import pages.FormSubmissionPage;

public class FormSubmissionTest extends Base{
	@Test
    public void FormsubmissionTest() throws InterruptedException {

		FormSubmissionPage formsubmission= new FormSubmissionPage(driver);

		formsubmission.FormSubmissionProccess();
        Thread.sleep(3000);
        
     // Verify Registration Success
        formsubmission.verifyFormSubmissionSuccess();

        // Wait before closing browser
        Thread.sleep(5000);

    }

}
