package basicSeleniumPractice;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckBox {

	public static void main(String[] args) {
		
		// 1. Setup: Points the system to the location of the Chrome driver executable
		System.setProperty("webdriver.chrome.driver", ".\\Drivers\\chromedriver.exe");
		
		// 2. Initialization: Launches a new Chrome browser instance
		WebDriver driver = new ChromeDriver();
		
		// 3. Browser Configuration: Clears history/cookies and maximizes the window
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		
		// 4. Timeouts: Sets global waits to ensure elements load before the script fails
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		
		// 5. Navigation: Opens the target URL
		driver.get("https://automationtesting.co.uk/dropdown.html#");
		
		// 6. Element Identification: 
		// Locates the actual checkbox input (for checking status) 
		// and the label (for clicking/interaction)
		WebElement redChkBox = driver.findElement(By.id("cb_red"));
		WebElement redLabel = driver.findElement(By.xpath("//label[@for='cb_red']"));
		
		// 7. Logic: Check if the checkbox is already checked
		if(redChkBox.isSelected()) {
			// If true, print status and click the label to UNCHECK it
			System.out.println("Checkbox Status: " + redChkBox.isSelected());
			redLabel.click();
			System.out.println("Red checkbox was selected by default. Clicked it to deselect.");
		}
		else {
			// If false, it stays unchecked and prints this message
			System.out.println("Red checkbox was not selected; no action taken.");
		}
		
		// 8. Termination: Closes all browser windows and ends the WebDriver session
		driver.quit();
	}
}