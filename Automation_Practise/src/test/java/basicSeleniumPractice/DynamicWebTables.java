package basicSeleniumPractice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicWebTables {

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
		List<WebElement> col = driver.findElements(By.xpath("//table[@id='taskTable']//th"));
		// getting no of column
		System.out.println(col.size());
		// printing column name
		for (WebElement allCols : col) {
			System.out.println(allCols.getText());
		}

		System.out.println("----------------------------------");
		// printing header
		// get all xpath for all table> then thead
		WebElement header = driver.findElement(By.xpath("//table[@id='taskTable']//thead"));
		System.out.println(header.getText());

		System.out.println("----------------------------------");

		// printing all row with header
		// finding no of rows in a table every tr tag represent no of rows
		// get all xpath for all table> then tr tag
		List<WebElement> rowWithHeader = driver.findElements(By.xpath("//table[@id='taskTable']//tr"));
		// getting no of rows
		System.out.println(rowWithHeader.size());
		// printing no of rows
		for (WebElement rows : rowWithHeader) {
			System.out.println(rows.getText());
		}

		System.out.println("----------------------------------");
		// printing all row without header
		// finding no of rows in a table every tr tag represent no of rows
		// get all xpath for all table> then tr tag>td
		List<WebElement> rowWithoutHeader = driver.findElements(By.xpath("//table[@id='taskTable']//tr//td"));
		// getting no of rows
		System.out.println(rowWithoutHeader.size());
		// printing no of rows
		for (WebElement rowsNoHeader : rowWithoutHeader) {
			System.out.println(rowsNoHeader.getText());
		}
		
		System.out.println("----------------------------------");
		//getting element from table and compare
		WebElement chromeCPU = driver.findElement(By.xpath("//tr[td='Chrome']//td[contains(text(),'%')]"));
		WebElement chromeCPULoad = driver.findElement(By.xpath("//strong[@class='chrome-cpu']"));
		
		if(chromeCPU.getText().equalsIgnoreCase(chromeCPULoad.getText())) {
			System.out.println("Match CPU in Table: " + chromeCPU.getText() + ". And CPU load of Chrome process: " + " " +  chromeCPULoad.getText());
		}
		else {
			System.out.println("No Match");
			
		}
		
	
		
	

	}

}
