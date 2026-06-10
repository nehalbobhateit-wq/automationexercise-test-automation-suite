package testScripts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Script1 {

	WebDriver driver;

	@BeforeTest
	void launchApplication() {
		driver=new ChromeDriver();
		driver.get("https://automationexercise.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	@Test (priority = 1)
	void testHomeIsPageDisplayed() {
		SoftAssert softAssert=new SoftAssert();
		softAssert.assertTrue(driver.findElement(By.cssSelector("img[alt=\"Website for automation practice\"]")).isDisplayed());
		String actualtext=driver.findElement(By.xpath("//p[text()=\"Copyright © 2021 All rights reserved\"]")).getText();
		softAssert.assertEquals(actualtext,"Copyright © 2021 All rights reserved");
		softAssert.assertAll();
	}
	@Test(priority = 2)
	void testClickOnSignupAndLogin() {
		driver.findElement(By.cssSelector("a[href=\"/login\"]")).click();
	}
	
	@AfterTest
	void closeApplication() {
		driver.quit();
	}

}
