package scripts;

import java.nio.file.Paths;
import org.testng.annotations.Test;
import playwrightCore.BaseTest;

public class NaukriUpdateResumeTest extends BaseTest {
	
	
	@Test
	public void updateResumeOnPortal() {
		page.waitForLoadState();
		test.info("1.0: Login into application");
		page.locator("xpath=//a[text()='Login']").click();
		
		test.info("1.1: Enter username and password");
		page.locator("xpath=//input[@placeholder='Enter your active Email ID / Username']").fill("sh.sachin020@gmail.com");
		page.locator("xpath=//input[@placeholder='Enter your password']").fill("Password@123");
		page.locator("xpath=//button[text()='Login']").click();
		
		test.info("2.0: Navigate to Profile Home Page in application");
		page.locator("xpath=//div[@class='view-profile-wrapper']/a").click();
		
		test.info("3.0: Upload/Update resume in application");
		page.setInputFiles("//div[@class='uploadContainer']/input[@id='attachCV']", Paths.get("C:\\Users\\SACHIN\\eclipse-workspace\\Playwright_Bot\\Resume.pdf"));
		try {
			Thread.sleep(9000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		page.waitForLoadState();

	}

}
