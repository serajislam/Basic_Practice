package basicSelenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTable {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", ".\\Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		
		driver.get("https://testautomationpractice.blogspot.com/#");
		
/*
		
		// Handling static table
		// finding no of rows in a table every tr tag represent no of rows
		List<WebElement> rows = driver.findElements(By.xpath("//table[@name='BookTable']//tr"));
		System.out.println(rows.size());
		//printing all row
		for(WebElement allRows:rows) {
			System.out.println(allRows.getText());
		}
		
		// finding no of column in a table 
		List<WebElement> col = driver.findElements(By.xpath("//table[@name='BookTable']//th"));
		System.out.println(col.size());
		//printing all col
		for(WebElement allCol:col) {
			System.out.println(allCol.getText());
		}
		
		// finding specific row/column data from table
		WebElement specData = driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]//td[3]"));
		System.out.println(specData.getText());
		
		//printing  header
		WebElement header = driver.findElement(By.xpath("//table[@name='BookTable']//tbody//tr[1]"));
		System.out.println(header.getText());
		
*/	
		//Handling Dynamic table
		List<WebElement> rows = driver.findElements(By.xpath("//table[@id='taskTable']//tbody//tr"));
		System.out.println(rows.size());
		
		for(int r =1;r<=rows.size();r++) 
		{
			WebElement name = driver.findElement(By.xpath("//table[@id='taskTable']//tbody//tr["+r+"]//td[1]"));
			
			if(name.getText().equalsIgnoreCase("Firefox")) 
			{
				
				WebElement ffDisk = driver.findElement(By.xpath("//td[normalize-space()='Firefox']//following-sibling::*[contains(text(),'MB/s')]"));
				String disk = ffDisk.getText();
				
				WebElement actFFDisk = driver.findElement(By.xpath("//strong[@class='firefox-disk']"));
				
				String ffDiskValue = actFFDisk.getText();
				
				if(disk.contains(ffDiskValue)) {
					System.out.println("Firefox disk is equal");
				}
				else
				{
					System.out.println("Firefox disk is not equal");
				}
				break;
				
			}
			
		}
		
}

}
