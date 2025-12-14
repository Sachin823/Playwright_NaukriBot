package scripts;

import java.nio.file.Paths;
import java.util.Arrays;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class FirstTest {

	@Test
	public void playwrightfirstScript() {
		Playwright playwright= Playwright.create();
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setArgs(Arrays.asList("--start-maximized")).setHeadless(true));
		BrowserContext context = browser.newContext(new Browser.NewContextOptions().setUserAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36"));
		Page page = context.newPage();
		page.navigate("https://www.naukri.com/");
		page.waitForLoadState();
		page.locator("xpath=//a[text()='Login']").click();
		page.locator("xpath=//input[@placeholder='Enter your active Email ID / Username']").fill("sny@gmail.com");
		page.locator("xpath=//input[@placeholder='Enter your password']").fill("Password@123");
		page.locator("xpath=//button[text()='Login']").click();
		page.locator("xpath=//div[@class='view-profile-wrapper']/a").click();
		page.setInputFiles("//div[@class='uploadContainer']/input[@id='attachCV']", Paths.get("C:\\Users\\SACHIN\\eclipse-workspace\\Playwright_Bot\\Resume.pdf"));
		Locator msg = page.locator("//p[text()='Success']");
		Assert.assertEquals(msg.innerText(), "Success");
		page.waitForLoadState();


		
	}
}
