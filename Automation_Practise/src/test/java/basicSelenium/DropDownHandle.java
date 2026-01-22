package basicSelenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownHandle {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", ".\\Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		
/*	
		
		driver.get("https://testautomationpractice.blogspot.com/#");
		
		//selcting value from regular dropdown
		WebElement selCountry = driver.findElement(By.xpath("//select[@id='country']"));
		Select sel = new Select(selCountry);
		//selecting by visible text
		//sel.selectByVisibleText("Japan");
		//selecting by value
		//sel.selectByValue("brazil");
		//selecting by index
		//sel.selectByIndex(7);
		
		// capture options from dropdown 
		List<WebElement> totalOptions = sel.getOptions();
		System.out.println(totalOptions.size());
		
		//print all the options using enhence for loop
		for(WebElement el:totalOptions) {
			System.out.println(el.getText());
		}
		
*/
		
		//bootstrap dropdown
		driver.get("https://play2.automationcamp.ir/");
		driver.findElement(By.xpath("//select[@id='option']")).click();
		
		//selecting single option
		driver.findElement(By.xpath("//input[@value='Java']")).click();
		
		
		//selecting multiple options
/*		
			List<WebElement> bootstrapEl= driver.findElements(By.xpath("//ul[contains(@class,'multiselect')]//label"));
			
			for(WebElement el:bootstrapEl) {
				String optionsText = el.getText();
				
				if(optionsText.equalsIgnoreCase("java") || optionsText.equalsIgnoreCase("python") || optionsText.equalsIgnoreCase("oracle")) {
					
					el.click();
				}
			}
			

*/
		
		
	}

}
