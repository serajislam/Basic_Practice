package basicSeleniumPracticeDemo;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class DynamicWebTables {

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
		List <WebElement> cols = driver.findElements(By.xpath("//table[@id='taskTable']//th"));
		System.out.println(cols.size());
		//printing header
		for(WebElement columns:cols) {
			System.out.print(columns.getText() + " | ");
		}
		System.out.println();
		
		System.out.println("-----------------------------------------------------------------");
		
		//finding number of row no header
		List <WebElement> rows = driver.findElements(By.xpath("//table[@id='taskTable']//tr//td"));
		System.out.println(rows.size());
	*/
/*		
		//printing header
		//th represent table  head
		List <WebElement> rows = driver.findElements(By.xpath("//table[@id='taskTable']//tr"));
		System.out.println(rows.size());
		System.out.println("-----------------------------------------------------------------");
		List <WebElement> header =rows.get(0).findElements(By.tagName("th "));
		for(WebElement headers:header) {
			System.out.print(headers.getText() + " | ");
		}
		System.out.println();
		
		//Printing table data
		//td represent table data
		for(int i=1;i<rows.size();i++) {
			List <WebElement> data =rows.get(i).findElements(By.tagName("td"));
			for(WebElement tableData:data) {
				System.out.print(tableData.getText() + " | ");
			}
			System.out.println();
		}
		
	*/
		
		//capturing table data from dynamic table & comparing with actual data
		WebElement firefoxMemory = driver.findElement(By.xpath("//tr[td='Firefox']//td[contains(text(),'MB') and not(contains(text(),'/s'))]"));
		WebElement firefoxProcessMemory = driver.findElement(By.xpath("//strong[@class='firefox-memory']"));
		if(firefoxMemory.getText().equalsIgnoreCase(firefoxProcessMemory.getText())) {
			System.out.println("Match: " + firefoxProcessMemory.getText());
			
		}
		else {
			System.out.println("No Match");
		}
		
		
	}

}
