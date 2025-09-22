package windowScroll;

import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;

import junit.framework.Assert;

import org.openqa.selenium.JavascriptExecutor;

public class Scrolling {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		/// js.executeScript("window(scroll(0,5000))");
		WebElement element = driver.findElement(By.xpath("//legend[.='Web Table Fixed header']"));
		js.executeScript("arguments[0].scrollIntoView(true);", element);
		js.executeScript("document.querySelector('.tableFixHead').scrollTop = 500;");
		List<WebElement> columnData = driver.findElements(By.cssSelector(".tableFixHead td:nth-child(4)"));
		int sum = 0;
		for (int i = 0; i < columnData.size(); i++) {

			sum = sum + Integer.parseInt(columnData.get(i).getText());
		}
		System.out.println("Sum of the total element is :" + sum);
		int totalSum = Integer.parseInt(
				driver.findElement(By.xpath("//div[text()=' Total Amount Collected: 296 ']")).getText().split(":")[1]
						.trim());
		Assert.assertEquals(totalSum, sum);

	}

}
