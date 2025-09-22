package dropDowns;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class StaticDropDowns {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		WebElement Loc = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
		Select staticDrop = new Select(Loc);
		staticDrop.selectByIndex(3);
		System.out.println(staticDrop.getFirstSelectedOption().getText());
		staticDrop.selectByValue("INR");
		System.out.println(staticDrop.getFirstSelectedOption().getText());
		staticDrop.selectByContainsVisibleText("AED");
		System.out.println(staticDrop.getFirstSelectedOption().getText());
	}

}
