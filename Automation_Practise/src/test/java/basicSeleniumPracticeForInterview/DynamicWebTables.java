package basicSeleniumPracticeForInterview;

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
		//getting xpath of table till tr tag
		List<WebElement> rows= driver.findElements(By.xpath("//table[@id='taskTable']//tr"));
		
		//printing header by tag name th
		List<WebElement> header = rows.get(0).findElements(By.tagName("th"));
		for(WebElement headers:header) {
			System.out.print(headers.getText() + " | ");
		}
		System.out.println();
		
		//printing all data by tag name td
		for(int i=1;i<rows.size();i++) {
			List<WebElement> tableData =rows.get(i).findElements(By.tagName("td"));
			for(WebElement data: tableData) {
				System.out.print(data.getText() + " | ");
			}
			System.out.println();
		}
*/
		
		WebElement ChromeCPU = driver.findElement(By.xpath("//tr[td='Chrome']//td[contains(text(),'%')]"));
		WebElement ChromeProcessCPU = driver.findElement(By.xpath("//strong[@class='chrome-cpu']"));
		if(ChromeCPU.getText().equalsIgnoreCase(ChromeProcessCPU.getText())) {
			System.out.println("Match: " + ChromeProcessCPU.getText());
		}
		else {
			System.out.println("Not match");
		}
	}

}
