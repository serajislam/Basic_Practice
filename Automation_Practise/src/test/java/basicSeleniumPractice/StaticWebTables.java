package basicSeleniumPractice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticWebTables {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", ".\\Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));

		driver.get("https://testautomationpractice.blogspot.com/#");

		// finding no of column in a table
		// th tag represent column name
		// get all xpath for all table> then th tag
		List<WebElement> col = driver.findElements(By.xpath("//table[@name='BookTable']//th"));
		// getting no of column
		System.out.println(col.size());
		// printing column name
		for (WebElement allCol : col) {

			System.out.println("Column Name :" + allCol.getText());
		}

		System.out.println("----------------------------------");
		// printing header
		// get all xpath for all table> then tbody>tr>first index tag
		WebElement header = driver.findElement(By.xpath("//table[@name='BookTable']//tbody//tr[1]"));
		System.out.println(header.getText());

		System.out.println("----------------------------------");

		// printing all row with header
		// finding no of rows in a table every tr tag represent no of rows
		// get all xpath for all table> then tr tag
		List<WebElement> rows = driver.findElements(By.xpath("//table[@name='BookTable']//tr"));
		// getting no of rows
		System.out.println(rows.size());
		// printing rows name
		for (WebElement allRows : rows) {
			System.out.println(allRows.getText());
		}
		
		System.out.println("----------------------------------");

		// printing all row without header
		// finding no of rows in a table every tr tag represent no of rows
		// get all xpath for all table> then tr tag
		List<WebElement> rowsNoHeader = driver.findElements(By.xpath("//table[@name='BookTable']//tr//td"));
		System.out.println(rowsNoHeader.size());
		// printing rows name no header
		for (WebElement allRowsNoHeader : rowsNoHeader) {
			System.out.println(allRowsNoHeader.getText());
		}
		
		System.out.println("----------------------------------");
		
		// finding specific row/column data from table
		WebElement specColRow = driver.findElement(By.xpath("//table[@name='BookTable']//tr[6]//td[3]"));
		System.out.println(specColRow.getText());
		

	}

}
