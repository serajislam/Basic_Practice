package basicSeleniumPracticeForInterview;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class GoogleSearch {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.edge.driver", ".\\Drivers\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().window().maximize();
		
		driver.get("https://www.google.com/");
		WebElement typeIntoSearchBar = driver.findElement(By.name("q"));
		typeIntoSearchBar.sendKeys("Selenium");
		List<WebElement> search = driver.findElements(By.xpath("//ul[@role='listbox']//div[@role='option']"));
		System.out.println(search.size());
		for(WebElement autoSuggesion:search) {
			System.out.println(autoSuggesion.getText());
		}
		
		

	}

}
