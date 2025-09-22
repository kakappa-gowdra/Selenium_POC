package demo;

import org.openqa.selenium.chrome.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import org.openqa.selenium.*;

public class LoginPagePractice {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		String[]itemsToSelect= {"iphone X","Samsung Note 8","Nokia Edge","Blackberry"};
		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		String userName = driver.findElement(By.xpath("//i[contains(.,'rahulshettyacademy')]")).getText();
		driver.findElement(By.id("username")).sendKeys(userName);
		String password = driver.findElement(By.xpath("//i[contains(.,'learning')]")).getText();
		driver.findElement(By.id("password")).sendKeys(password);
		driver.findElement(By.xpath("(//span[@class='checkmark'])[2]")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("okayBtn")));
		driver.findElement(By.id("okayBtn")).click();
		WebElement options = driver.findElement(By.xpath("//select[@class='form-control']"));
		Select dropDown = new Select(options);
		dropDown.selectByValue("consult");
		driver.findElement(By.id("terms")).click();
		driver.findElement(By.id("signInBtn")).click();
		addItems(driver,itemsToSelect);
	}

	public static void addItems(WebDriver driver, String[] itemsToSelect) {

	}
}
