package com.WuerthElekronik.AbstractComponents;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;

public class LoginTestCases {
	private static final Logger logger = LogManager.getLogger(LoginTestCases.class);

	public static void main(String[] args) {
		WebDriver driver = null;
		String name = "rahul";
		String browser = "edge"; // Set to edge to test the fix
		try {
			if (browser.equalsIgnoreCase("chrome")) {
				System.out.println("Setting up ChromeDriver...");
				WebDriverManager.chromedriver().setup();
				driver = new ChromeDriver();
			} else if (browser.equalsIgnoreCase("edge")) {
				System.out.println("Setting up EdgeDriver manually...");
				// Manual setup for msedgedriver
				// String edgeDriverPath = "C:\\WebDrivers\\msedgedriver.exe";
				// System.setProperty("webdriver.edge.driver", edgeDriverPath);
				driver = new EdgeDriver();
				System.out.println("EdgeDriver initialized successfully.");
			} else {
				throw new IllegalArgumentException("Unsupported browser: " + browser);
			}
			driver.manage().window().maximize();
			System.out.println("Browser maximized.");
			String password = getPassword(driver);
			driver.get("https://rahulshettyacademy.com/locatorspractice/");
			System.out.println("Title: " + driver.getTitle());
			System.out.println("URL: " + driver.getCurrentUrl());
			driver.findElement(By.id("inputUsername")).sendKeys(name);
			driver.findElement(By.name("inputPassword")).sendKeys(password);
			driver.findElement(By.className("signInBtn")).click();

			// Wait for login success message
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
			String textOnWeb = wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("p"))).getText();
			System.out.println("Text on web: " + textOnWeb);
			Assert.assertEquals(textOnWeb, "You are successfully logged in.", "Login success message mismatch");
			System.out.println("Login successfully");
			String actual = driver.findElement(By.cssSelector("div[class='login-container'] h2")).getText();
			System.out.println("Username display: " + actual);
			Assert.assertEquals(actual, "Hello " + name + ",", "Username display mismatch");
			System.out.println("Get Successful message");
			driver.findElement(By.xpath("//button[text()='Log Out']")).click();
			System.out.println("Logged out successfully.");
		} catch (Exception e) {
			System.out.println("Test failed with exception: " + e.getMessage());
			e.printStackTrace();
		} finally {
			if (driver != null) {
				System.out.println("Closing browser...");
				driver.quit();
			}
		}
	}

	public static String getPassword(WebDriver driver) throws InterruptedException {
		driver.get("https://rahulshettyacademy.com/locatorspractice/");

		driver.findElement(By.linkText("Forgot your password?")).click();

		Thread.sleep(1000);

		driver.findElement(By.cssSelector(".reset-pwd-btn")).click();

		String passwordText = driver.findElement(By.cssSelector("form p")).getText();
		// Please use temporary password 'rahulshettyacademy' to Login.
		String password = passwordText.split("'")[1].split("'")[0];
		System.out.println("Get Password successfully");
		return password;

	}

}
