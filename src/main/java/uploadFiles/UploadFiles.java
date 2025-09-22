package uploadFiles;

import java.time.Duration;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import java.io.*;

public class UploadFiles {

	public static void main(String[] args) throws IOException, InterruptedException {
		String fruit = "Apple";
		String updatedValue = "500";
		String fileName = "C:\\Users\\kakappa.gowdra\\Downloads\\download.xlsx";
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/upload-download-test/index.html");
		driver.findElement(By.id("downloadButton")).click();
		Thread.sleep(Duration.ofSeconds(6));
		int column = getColumnNumber(fileName, "Price");
		int rowNumber = getRowNumber(fileName, "Apple");
		updateFile(fileName, column, rowNumber, updatedValue);
		WebElement upload = driver.findElement(By.xpath("//input[@type='file']"));
		upload.sendKeys(fileName);
		By toastMessage = By.cssSelector(".Toastify__toast-body");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(4));
		wait.until(ExpectedConditions.visibilityOfElementLocated(toastMessage));
		String message = driver.findElement(toastMessage).getText();
		System.out.println(message);
		Assert.assertEquals("Updated Excel Data Successfully.", message);
		wait.until(ExpectedConditions.invisibilityOfElementLocated(toastMessage));
		String columnID = driver.findElement(By.xpath("//div[text()='Price']")).getAttribute("data-column-id");
		String actualPrice = driver.findElement(By.xpath(
				"//div[text()='" + fruit + "']/parent::div/parent::div/div[@id='cell-" + columnID + "-undefined']"))
				.getText();
		System.out.println(actualPrice);
		Assert.assertEquals(actualPrice, "500");

	}

	private static int getColumnNumber(String fileName, String columnName) throws IOException {
		try (FileInputStream fis = new FileInputStream(fileName); XSSFWorkbook workbook = new XSSFWorkbook(fis)) {
			XSSFSheet sheet = workbook.getSheet("Sheet1");
			if (sheet == null) {
				System.err.println("Sheet 'Sheet1' not found");
				return -1;
			}
			Row firstRow = sheet.getRow(0);
			if (firstRow == null) {
				System.err.println("Header row not found");
				return -1;
			}
			Iterator<Cell> cells = firstRow.cellIterator();
			int columnNumber = 1; // 1-based index for Excel
			while (cells.hasNext()) {
				Cell cell = cells.next();
				if (cell != null && cell.getCellType() == CellType.STRING
						&& cell.getStringCellValue().trim().equalsIgnoreCase(columnName)) {
					System.out.println("Found column '" + columnName + "' at position: " + columnNumber);
					return columnNumber;
				}
				columnNumber++;
			}
			System.err.println("Column '" + columnName + "' not found");
			return -1;
		}
	}

	private static boolean updateFile(String fileName, int column, int rowNumber, String price)
			throws FileNotFoundException {
		FileInputStream fis = new FileInputStream(fileName);
		try (XSSFWorkbook workbook = new XSSFWorkbook(fis)) {
			XSSFSheet sheet = workbook.getSheet("Sheet1");
			Row rowField = sheet.getRow(rowNumber - 1);
			Cell cellField = rowField.getCell(column - 1);
			cellField.setCellValue(price);
			FileOutputStream fos = new FileOutputStream(fileName);
			workbook.write(fos);
			fis.close();
			fos.close();
			return true;

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}

	private static int getRowNumber(String fileName, String string) throws FileNotFoundException {
		FileInputStream fis = new FileInputStream(fileName);
		try (XSSFWorkbook workbook = new XSSFWorkbook(fis)) {
			XSSFSheet sheet = workbook.getSheet("Sheet1");
			Iterator<Row> rows = sheet.iterator();
			int cellIndex = 0;
			while (rows.hasNext()) {
				Row row = rows.next();
				Iterator<Cell> cells = row.cellIterator();
				while (cells.hasNext()) {
					Cell cell = cells.next();
					if (cell.getCellType() == CellType.STRING && cell.equals("Apple")) {
						cellIndex++;
					}
				}
			}
			return cellIndex;
		} catch (IOException e) {
			e.printStackTrace();
		}
		return -1;
	}

}
