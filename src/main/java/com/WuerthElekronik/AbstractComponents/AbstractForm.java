package com.WuerthElekronik.AbstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AbstractForm {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		// WebDriver driver = new FirefoxDriver();
		// WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		// System.setProperty("webDriver.chrome.driver.", "");
		// driver.get("https://grok.com/chat/eaad7181-796e-43e9-a9cd-363e3f75a9da");
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		driver.findElement(By.id("inputUsername")).sendKeys("kakappa");
		driver.findElement(By.name("inputPassword")).sendKeys("12345");
		driver.findElement(By.className("submit")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		String element = driver.findElement(By.cssSelector("p.error")).getText();
		System.out.println(element);
		driver.findElement(By.linkText("Forgot your password?")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.findElement(By.cssSelector("input[placeholder='Name']")).sendKeys("rahul");
		driver.findElement(By.xpath("//form/input[2]")).sendKeys("kiran123@gmail.com");
		driver.findElement(By.cssSelector("form input:nth-child(4)")).sendKeys("1234567890");
		driver.findElement(By.cssSelector("button.reset-pwd-btn")).click();
		String msg = driver.findElement(By.cssSelector(".infoMsg")).getText();
		String password = msg.substring(31, 49);
		System.out.println("Password : "+password);
		driver.findElement(By.xpath("//button[@class='go-to-login-btn']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.findElement(By.cssSelector("input#inputUsername")).sendKeys("rahul");
		driver.findElement(By.xpath("//input[@name='inputPassword']")).sendKeys(password);
		// driver.findElement(By.xpath("//input[@value='rmbrUsername']")).click();
		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(5000);
		driver.findElement(By.id("chkboxOne")).click();
		driver.findElement(By.xpath("//button[contains(@type,'submit')]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		String message = driver.findElement(By.xpath("//p[@style]")).getText();
		System.out.println(message);

		// driver.quit();
	}

}