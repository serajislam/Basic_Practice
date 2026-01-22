package basicSeleniumPracticeDemo;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class StaticWebTables {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.edge.driver", ".\\Drivers\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().window().maximize();
		
		driver.get("https://testautomationpractice.blogspot.com/#");
	
/*
		//finding number of column
		List<WebElement> col = driver.findElements(By.xpath("//table[@name='BookTable']//th"));
		System.out.println(col.size());
		for(WebElement column:col) {
			System.out.print(column.getText() + " | ");
		}
		System.out.println();
		
		
		
		//finding number of row. no header
		//get expath of all table>tr tag>td since tr represent table row
		List<WebElement> allRows = driver.findElements(By.xpath("//table[@name='BookTable']//tr//td"));
		System.out.println(allRows.size());
	*/
		
		
		//printing row & header  
		//get expath of all table>tr tag since tr represent table row
		List<WebElement> rows = driver.findElements(By.xpath("//table[@name='BookTable']//tr"));
		//System.out.println(rows.size());
		
		
		//printing header
		//th represent table  head
		List<WebElement> header = rows.get(0).findElements(By.tagName("th"));
		for(WebElement headers:header ) {
			System.out.print(headers.getText() + " | ");
		}
		System.out.println();
	
		//Printing table data
		//td represent table data
		for(int i=1;i<rows.size();i++) {
			List<WebElement> col =rows.get(i).findElements(By.tagName("td"));
			for(WebElement columns:col) {
				System.out.print(columns.getText() + " | ");
			}
			System.out.println();
		}
		
		
			
	}

}
