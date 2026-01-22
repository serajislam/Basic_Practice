package basicSeleniumPracticeForInterview;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class WebTable {

	public static void main(String[] args) {
		
			System.setProperty("webdriver.edge.driver", ".\\Drivers\\msedgedriver.exe");
			WebDriver driver = new EdgeDriver();
			driver.manage().deleteAllCookies();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
			driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
			driver.manage().window().maximize();
			
			driver.get("https://testautomationpractice.blogspot.com/#");

/*
			//static webtable
			//finding number of columns
			List<WebElement> col = driver.findElements(By.xpath("//table[@name='BookTable']//tbody//th"));
			System.out.println(col.size());
			
			//finding number of rows
			List<WebElement> rows = driver.findElements(By.xpath("//table[@name='BookTable']//tbody//tr//td"));
			System.out.println(rows.size());
			
			//printing header
			List<WebElement> columns = driver.findElements(By.xpath("//table[@name='BookTable']//tbody//tr"));
			List<WebElement> header = columns.get(0).findElements(By.tagName("th"));
			for(WebElement headers:header) {
				System.out.print(headers.getText() + "  ");
			}
			System.out.println();
			
			//printing total table data
			for(int i=1;i<columns.size();i++) {
				List<WebElement> data = columns.get(i).findElements(By.tagName("td"));
				for(WebElement allData:data) {
					System.out.print(allData.getText() + "  ");
				}
				System.out.println();
			}
			

			//pagination table data printing
			//getting total page
			
			List<WebElement> pages = driver.findElements(By.xpath("//ul[@id='pagination']/li/a"));
			for(int i=0;i<pages.size();i++) {
				pages.get(i).click();
				
				//getting table data
				List<WebElement> rows = driver.findElements(By.xpath("//table[@id='productTable']/tbody/tr"));
				System.out.println("-------------Data from page no: "+(i+1)+ "------------------");
				
				for(WebElement row:rows) {
					List<WebElement> td =row.findElements(By.tagName("td"));
					for(WebElement data:td) {
						System.out.print(data.getText() + "\t");
					}
					System.out.println();
				}
				
				
			}
			

			//selecting data based on condition
			
			String targetText = "Portable Charger";
			boolean found =false;
			List<WebElement> pages= driver.findElements(By.xpath("//ul[@id='pagination']/li/a"));
			for(int i=0;i<pages.size();i++) {
				pages.get(i).click();
				
				List<WebElement> rowData= driver.findElements(By.xpath("//table[@id='productTable']/tbody/tr//td"));
				for(WebElement data:rowData) {
					if(data.getText().equals(targetText)) {
						System.out.println("Text found page no: " + (i+1) + " " + data.getText());
						found=true;
						break;
					}
				}
				if(found)
					break;
				
			}
			if(!found) {
				System.out.println("Text not found");
			}
			

			
			//dynamic table
			
			//printing header
			List<WebElement> rows = driver.findElements(By.xpath("//table[@id='taskTable']/thead/tr"));
			List<WebElement> header = rows.get(0).findElements(By.tagName("th"));
			for(WebElement headers:header) {
				System.out.print(headers.getText() + " | ");
			}
			System.out.println();
			
			//printing table data
			List<WebElement> td = driver.findElements(By.xpath("//table[@id='taskTable']/tbody//tr"));
			for(int i=1;i<td.size();i++) {
				List<WebElement> data =td.get(i).findElements(By.tagName("td"));
				for(WebElement allData:data) {
					System.out.print(allData.getText() + " | ");
				}
				System.out.println();
			}
			
*/
			
			// dynamic table data and comparison
			WebElement ff = driver.findElement(By.xpath("//tr[td='Firefox']//td[contains(text(),'MB') and not(contains(text(),'/s'))]"));
			WebElement ffMemoryProcess = driver.findElement(By.xpath("//strong[@class='firefox-memory']"));
			
			if(ff.getText().equalsIgnoreCase(ffMemoryProcess.getText())) {
				System.out.println("Same "  + ff.getText());
			}
			else {
				System.out.println("Not same");
			}
			
	}

}
