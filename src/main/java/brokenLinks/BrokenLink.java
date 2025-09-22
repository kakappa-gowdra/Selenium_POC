package brokenLinks;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.net.http.HttpRequest;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.asserts.SoftAssert;

public class BrokenLink {

	public static void main(String[] args) throws MalformedURLException, IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
//		String url = driver.findElement(By.xpath("(//li[@class='gf-li']//a)[3]")).getAttribute("href");
//		System.out.println(url);
		SoftAssert a = new SoftAssert();
		List<WebElement> element = driver.findElements(By.cssSelector("li[class='gf-li'] a"));
		for (int i = 0; i < element.size(); i++) {
			String url = element.get(i).getAttribute("href");
			HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
			conn.setRequestMethod("HEAD");
			conn.connect();
			System.out.println(conn.getResponseCode());
			a.assertTrue(conn.getResponseCode() < 400, "Link is broken");
		}
		a.assertAll();
	}

}
