package com.WuerthElekronik.AbstractComponents;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;

public class WindowClass {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://google.com");
		driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/");
		driver.navigate().back();
		driver.navigate().forward();
	}

}
