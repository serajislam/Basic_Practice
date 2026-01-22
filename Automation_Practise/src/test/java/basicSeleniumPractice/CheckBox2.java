package basicSeleniumPractice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckBox2 {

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
		WebElement singleChkBox = driver.findElement(By.xpath("//input[@id='sunday']"));
		if(!singleChkBox.isSelected()) {
			singleChkBox.click();
		}
*/

		
/*
		//selecting all checkbox
		
		List<WebElement> allChkBox = driver.findElements(By.xpath("//input[@class = 'form-check-input' and @type='checkbox']"));
		
		for(WebElement checkBoxes:allChkBox) {
			checkBoxes.click();
		}
		
*/		
		
		//selecting  checkbox based on condition
		
		String sun = "Sunday";
		String thus = "thursday";
		List<WebElement> allChkBox = driver.findElements(By.xpath("//input[@class = 'form-check-input' and @type='checkbox']"));
		
		for(WebElement chkBoxes:allChkBox) {
			String domAttValue = chkBoxes.getDomAttribute("id");
			if(domAttValue.equalsIgnoreCase(sun) || domAttValue.equalsIgnoreCase(thus)) {
				chkBoxes.click();
			}
		}

	}

}
