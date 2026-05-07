package com.actitime.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class DriverFactory {
	public static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

	public static WebDriver getDriver() {
		return driver.get();
	}

	public static void initDriver() {
		String BROWSER = ConfigReader.get("browser");
		if (BROWSER == null) {
			BROWSER = "chrome";
		}

		if (BROWSER.equalsIgnoreCase("chrome")) {
			driver.set(new ChromeDriver());
		} else if (BROWSER.equalsIgnoreCase("edge")) {
			driver.set(new EdgeDriver());
		} else {
			System.out.println("Unsupported Browser : " + BROWSER);
		}

		getDriver().manage().window().maximize();
	}

	public static void quitDriver() {
		if (getDriver() != null) {
			getDriver().quit();
			driver.remove();
		}
	}

}
