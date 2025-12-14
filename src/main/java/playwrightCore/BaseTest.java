package playwrightCore;

import java.lang.reflect.Method;
import java.util.Arrays;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import utils.ExtentManager;
import utils.screenshotUtil;

public class BaseTest {
	
	public static Playwright playwright;
	public static Page page;
	public static String url="https://www.naukri.com/";
	public static ExtentReports extent;
	public static ExtentTest test;
	
	
	/*
	 * @BeforeMethod public void setup(Method method) {
	 * extent=ExtentManager.getInstanceOfExtentReport();
	 * test=extent.createTest(method.getName()); try { Playwright playwright =
	 * Playwright.create(); Browser browser = playwright.chromium().launch(new
	 * LaunchOptions().setArgs(Arrays.asList("--start-maximized")).setHeadless(false
	 * )); BrowserContext context = browser.newContext(new
	 * Browser.NewContextOptions().setViewportSize(null)); page = context.newPage();
	 * page.navigate(url); System.out.println(page.title()); Thread.sleep(8000);
	 * 
	 * } catch (Exception e) { } }
	 */
	
	@BeforeMethod
	public void setup(Method method) {
		extent=ExtentManager.getInstanceOfExtentReport();
		test=extent.createTest(method.getName());
		try {
			Playwright playwright = Playwright.create();
			  Browser browser = playwright.firefox().launch(new LaunchOptions().setHeadless(true));
			  BrowserContext context = browser.newContext(new Browser.NewContextOptions().setUserAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36"));
			  page = context.newPage();
			  page.navigate(url);
			  System.out.println(page.title());
			  Thread.sleep(8000);
			
		} catch (Exception e) {
		}
	}
	
	@AfterMethod
	public void tearDown(ITestResult result) {
		if (result.getStatus()==ITestResult.SUCCESS) {
			test.pass("Test Passed");
		}else if (result.getStatus()==ITestResult.FAILURE) {
			test.fail(result.getThrowable());
			String screenShotPath=screenshotUtil.getScreenshot(page, result.getName());
			test.addScreenCaptureFromPath(screenShotPath);
		}else {
			test.skip("Test skipped");
		}
		extent.flush();
		page.close();
	}

}
