package basicSeleniumPracticeDemo;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.edge.driver", ".\\Drivers\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().window().maximize();
		
		driver.get("https://testautomationpractice.blogspot.com/#");
		
		//dropdown handle
		WebElement dropdown = driver.findElement(By.id("country"));
		Select selectCountry = new Select(dropdown);
		List<WebElement> dropdownOption = selectCountry.getOptions();
		
		//getting size
		System.out.println("Total dropdown options: "+ dropdownOption.size());
		
		System.out.println("-------------------");
		
		//printing all options
		for(WebElement options:dropdownOption) {
			System.out.println(options.getText());
		}
				
		System.out.println("-------------------");
		
		//selecting country based on condition
		String tagtetedCountry = "China";
		boolean found = false;
		for(WebElement options:dropdownOption) {
			if(options.getText().equalsIgnoreCase(tagtetedCountry)) {
				String selectedCountry = options.getText();
				options.click();
				System.out.println("Selected Country: " + selectedCountry);
				found=true;
				break;
			}
		}
		
		if(!found) {
			System.out.println("Target country does not exist in dropdown");
		}
	}

}
