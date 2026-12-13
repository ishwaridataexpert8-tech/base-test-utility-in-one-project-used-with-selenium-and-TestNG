package com.test;

import static org.testng.Assert.assertEquals;

import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.base.BroswerSetup;
import com.utility.ExcelsheetReader;
import com.utility.PropertiesReader;

public class LoginTest extends BroswerSetup {

	Properties prop;
	String username;
	String password;

	@BeforeMethod
	public void setup() throws IOException {
		startBrowser();
		prop = PropertiesReader.readProperties();
		driver.get(prop.getProperty("url"));
		username = ExcelsheetReader.getData(1, 0);
		password = ExcelsheetReader.getData(1, 1);
	}

	@Test
	public void validLoginTest() {
		driver.findElement(By.id("email")).sendKeys(username);
		driver.findElement(By.id("password")).sendKeys(password);
		driver.findElement(By.xpath("//*[@id=\"form\"]/div[3]/div/button")).click();

		String actualTitle = driver.getTitle();
		assertEquals(actualTitle, "javaByKiran | Dashboard");
		System.out.println("Login Successfull");
	}

	@AfterMethod
	public void closeBrowser() {
		driver.quit();
		System.out.println("Browser Closed");
	}
}
