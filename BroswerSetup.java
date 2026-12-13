package com.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BroswerSetup {

	public static WebDriver driver;
	public static void startBrowser()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}
	
}
