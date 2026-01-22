package basicSelenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckBox {

	public static void main(String[] args) {
		
		
		
		System.setProperty("webdriver.chrome.driver", ".\\Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		
		driver.get("https://testautomationpractice.blogspot.com/#");

/*
		//selecting single checkbox
		WebElement sinChk = driver.findElement(By.xpath("//input[@id='saturday']"));
		sinChk.click();
		
*/
	
		
/*
		//selecting all checkbox
		List<WebElement> allChkBox = driver.findElements(By.xpath("//input[@class='form-check-input' and @type = 'checkbox']"));
		for(WebElement chkBox:allChkBox) {
			chkBox.click();
			
		}
*/
		
		//selecting specific check box based on condition
		
		String sun = "sunday";
		String sat = "Saturday";
		List<WebElement> allChkBox = driver.findElements(By.xpath("//input[@class='form-check-input' and @type = 'checkbox']"));
		
		for(WebElement chkBox:allChkBox) {
			
			String chkBoxAttibute = chkBox.getDomAttribute("id");
			if(chkBoxAttibute.equalsIgnoreCase(sun) || chkBoxAttibute.equalsIgnoreCase(sat)) {
				chkBox.click();
			}
			
		}
		
		
		
		
		
	}

}
