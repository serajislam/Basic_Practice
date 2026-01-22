package basicSeleniumPracticeForInterview;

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
		//getting xpath of table till tr tag
		List<WebElement> rows= driver.findElements(By.xpath("//table[@name='BookTable']//tr"));

/*
		//printing header by tag name th
		List<WebElement> headers =rows.get(0).findElements(By.tagName("th"));
		for(WebElement header:headers) {
			System.out.print(header.getText() +" | ");
		}
		System.out.println();
		
		//printing all data by tag name td
		for(int i=1;i<rows.size();i++) {
			List<WebElement> data = rows.get(i).findElements(By.tagName("td"));
			for(WebElement allData:data) {
				System.out.print(allData.getText() + " | ");
			}
			System.out.println();
		}
	*/
		
		//printing data based on condition
		String targetData = "Javascript";
		boolean found = false;
		for(int i=1;i<rows.size();i++) {
			List<WebElement> data =rows.get(i).findElements(By.tagName("td"));
			for(WebElement allData:data) {
				if(allData.getText().equals(targetData)) {
					System.out.println("Text match " + allData.getText());
					found=true;
					break;
				}
			}
		}
		if(!found) {
			System.out.println(" Not match");
		}
	}

}
