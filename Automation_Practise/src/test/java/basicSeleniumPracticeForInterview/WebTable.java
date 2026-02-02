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
			
			driver.get("https://play2.automationcamp.ir/");


			//static web table 
			
			List<WebElement> rows = driver.findElements(By.xpath("//div[@class='main']//fieldset//table/tbody/tr"));
			
			//printing header
			
			
			
			
			
	}

}
