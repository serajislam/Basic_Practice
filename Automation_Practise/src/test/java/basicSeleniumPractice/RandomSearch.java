package basicSeleniumPractice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RandomSearch {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", ".\\Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		
		driver.get("https://www.google.com/");
		WebElement searchBox = driver.findElement(By.name("q"));
		searchBox.sendKeys("selenium with java");
		
		//List<WebElement> searchResults=driver.findElements(By.xpath("//div[@id='sac-autocomplete-results-container']//div[@role='row']"));
		
		List<WebElement> searchResults=driver.findElements(By.xpath("//ul[@role='listbox']//li//div[@role='option']"));
		
		System.out.println(searchResults.size());
		//String targetEle = "iphone 17 pro max";
		
		for(WebElement searchSuggession:searchResults) {
			
			/*
			if(searchSuggession.getText().equalsIgnoreCase(targetEle))
			{
				searchSuggession.click();
				break;
				
			}
			*/
			System.out.println(searchSuggession.getText());
		}
		

	}

}
