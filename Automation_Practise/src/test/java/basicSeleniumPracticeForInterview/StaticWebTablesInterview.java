package basicSeleniumPracticeForInterview;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class StaticWebTablesInterview {

	public static void main(String[] args) {

		//System.setProperty("webdriver.edge.driver", ".\\Drivers\\msedgedriver.exe");
		WebDriverManager.edgedriver().setup();
		WebDriver driver = new EdgeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().window().maximize();
		
		driver.get("https://testautomationpractice.blogspot.com/");
/*
		//reading and print headers
		List<WebElement> cols = driver.findElements(By.xpath("//table[@name='BookTable']/tbody/tr"));
		List<WebElement> header = cols.get(0).findElements(By.tagName("th"));
		for(WebElement headers: header ) {
			System.out.print(headers.getText() + " | ");
		}
		
		
		
		//reading and print table data
		List<WebElement> rows = driver.findElements(By.xpath("//table[@name='BookTable']/tbody/tr"));
		
		for(int i=1;i<rows.size();i++) {
			List<WebElement> row = rows.get(i).findElements(By.tagName("td"));
			for(WebElement data:row) {
				System.out.print(data.getText() + " | ");
			}
			System.out.println();
		}
		

		
		//reading all table
		List<WebElement> rows = driver.findElements(By.xpath("//table[@name='BookTable']/tbody/tr"));
		List<WebElement> header =rows.get(0).findElements(By.tagName("th"));
		for(WebElement headers:header) {
			System.out.print(headers.getText() + " | ");
		}
		System.out.println();
		
		for(int i=1;i<rows.size();i++) {
			List<WebElement> data = rows.get(i).findElements(By.tagName("td"));
			for(WebElement tableData:data) {
				System.out.print(tableData.getText() + " | ");
			}
			System.out.println();
		}
*/
		//reading based on condition
		
		String expText = "JAVA";
		boolean found = false;
		List<WebElement> rows=driver.findElements(By.xpath("//table[@name='BookTable']/tbody/tr"));
		
		for(int i=1;i<rows.size();i++) {
			List<WebElement> rowData=rows.get(i).findElements(By.tagName("td"));
			for(WebElement data: rowData) {
				if(data.getText().equals(expText)) {
					System.out.println("Text match : " + data.getText());
					found=true;
				}
			}
		}
		
		if(!found) {
			System.out.println("Text not found");
		}
	
	}

}
