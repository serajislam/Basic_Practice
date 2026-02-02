package basicSeleniumPracticeForInterview;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class PaginationWebTableInterview {

	public static void main(String[] args) {

		// System.setProperty("webdriver.edge.driver", ".\\Drivers\\msedgedriver.exe");
		WebDriverManager.edgedriver().setup();
		WebDriver driver = new EdgeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().window().maximize();

		driver.get("https://testautomationpractice.blogspot.com/#");
		
		List<WebElement> pages = driver.findElements(By.xpath("//ul[@id='pagination']/li/a"));
		
		for(int i=0;i<pages.size();i++) {
			pages.get(i).click();
			
			List<WebElement> rows = driver.findElements(By.xpath("//table[@id='productTable']/tbody/tr"));
			System.out.println("------------data from page: " + (i+1) + "------------------------");
			
			for(WebElement cell:rows) {
				List<WebElement> cellData = cell.findElements(By.tagName("td"));
				for(WebElement data: cellData) {
					System.out.print(data.getText() + " | ");
				}
				System.out.println();
			}
									
		}
		
		
		
	}

}
