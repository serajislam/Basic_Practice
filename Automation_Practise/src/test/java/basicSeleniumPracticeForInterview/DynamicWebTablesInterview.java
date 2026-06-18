package basicSeleniumPracticeForInterview;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DynamicWebTablesInterview {

	public static void main(String[] args) {
		
		//System.setProperty("webdriver.edge.driver", ".\\Drivers\\msedgedriver.exe");
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().window().maximize();
		
		driver.get("https://testautomationpractice.blogspot.com/");

		List<WebElement> rows=driver.findElements(By.xpath("//table[@id='taskTable']/thead/tr"));
		
		List<WebElement> header= rows.get(0).findElements(By.tagName("th"));
		for(WebElement headers:header) {
			System.out.print(headers.getText() + " | ");
		}
		System.out.println();
		
		
		List<WebElement> tableData = driver.findElements(By.xpath("//table[@id='taskTable']/tbody/tr"));
		for(int i=0;i<tableData.size();i++) {
			List<WebElement> data = tableData.get(i).findElements(By.tagName("td"));
			for(WebElement allData:data) {
				System.out.print(allData.getText() + " | ");
			}
			System.out.println();
		}
		

	}

}
