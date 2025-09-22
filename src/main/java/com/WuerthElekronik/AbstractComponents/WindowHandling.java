package com.WuerthElekronik.AbstractComponents;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;

public class WindowHandling {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/loginpagePractise/#");
		driver.findElement(By.cssSelector("a[class='blinkingText']")).click();
		Thread.sleep(9000);
		Set<String> windows = driver.getWindowHandles();
		Iterator<String> it = windows.iterator();
		String parentwindow = it.next();
		String childwindow = it.next();
		driver.switchTo().window(childwindow);
		String text = driver.findElement(By.xpath("//p[@class='im-para red']")).getText();
		String emailID = text.split("at")[1].trim().split(" ")[0];
		System.out.println(emailID);
		driver.switchTo().window(parentwindow);
		Thread.sleep(3000);
		driver.findElement(By.id("username")).sendKeys(emailID);
	}

}
