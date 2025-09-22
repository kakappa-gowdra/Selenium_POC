package demo;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import junit.framework.Assert;

public class ECommerceDemo {

	public static void main(String[] args) {
		String itemsList[] = { "Brocolli", "Cucumber", "Carrot", "Mushroom" };
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/seleniumPractise/");
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		addItems(driver, itemsList);
		driver.findElement(By.cssSelector("img[alt='Cart']")).click();
		driver.findElement(By.xpath("//div/button[text()='PROCEED TO CHECKOUT']")).click();
		// wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//button[@class='promoBtn']"))));
		driver.findElement(By.cssSelector("input.promoCode")).sendKeys("Rahul");
		driver.findElement(By.cssSelector("button.promoBtn")).click();
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//span[@class='promoInfo']"))));
		String msg = driver.findElement(By.xpath("//span[@class='promoInfo']")).getText();
		Assert.assertEquals(msg, "Invalid code ..!");
		System.out.println(msg);

	}

	public static void addItems(WebDriver driver, String itemsList[]) {
		List<WebElement> products = driver.findElements(By.xpath("//h4[@class='product-name']"));
		for (int i = 0; i < products.size(); i++) {
			String[] productName = products.get(i).getText().split("-");
			String product = productName[0].trim();
			List<String> itemsNeeded = Arrays.asList(itemsList);
			int j = 0;
			if (itemsNeeded.contains(product)) {
				j++;
				driver.findElements(By.xpath("//div[@class='product-action']//button")).get(i).click();
				if (j == itemsNeeded.size()) {
					break;
				}
			}
		}
	}
}