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
		
		//String expTxt = "Personal Shopper123";
		boolean found = false;
		
		//getting text to compare
		WebElement txt = driver.findElement(By.xpath("//tr[td='Firefox']//td[contains(text(),'MB') and not(contains(text(),'/s'))]"));
		String expTxt =txt.getText();
		
		List<WebElement> th = driver.findElements(By.xpath("//table[@id='taskTable']//thead"));
		List<WebElement> header=th.get(0).findElements(By.tagName("th"));
		for(WebElement h:header) {
			System.out.print(h.getText() + " | ");
		}
		System.out.println();
		
		List<WebElement> rows = driver.findElements(By.xpath("//table[@id='taskTable']//tbody//tr"));
		for(int i=1;i<rows.size();i++) {
			List<WebElement> data = rows.get(i).findElements(By.tagName("td"));
			for(WebElement allData:data) {
				if(allData.getText().equalsIgnoreCase(expTxt)) {
					System.out.println("Text match:  "  + allData.getText());
					found=true;
					break;
				}
			}
			
		}
		
		if(!found) {
			System.out.println("Text not found");
		}
		

	}

}
