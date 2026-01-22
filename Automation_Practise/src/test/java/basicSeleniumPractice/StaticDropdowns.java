package basicSeleniumPractice;

// Importing necessary Java and Selenium libraries
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class StaticDropdowns {

	public static void main(String[] args) {
		
		// Sets the system property to point to the location of the ChromeDriver executable
		System.setProperty("webdriver.chrome.driver", ".\\Drivers\\chromedriver.exe");
		
		// Initializes a new instance of the Chrome browser
		WebDriver driver = new ChromeDriver();
		
		// Clears all browser cookies to ensure a fresh session
		driver.manage().deleteAllCookies();
		
		// Maximizes the browser window to full screen
		driver.manage().window().maximize();
		
		// Sets the maximum time to wait for a page to load completely before throwing an error
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		
		// Sets a global wait time for the driver to poll the DOM when trying to find an element
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		
		// Navigates the browser to the specified URL
		driver.get("https://testautomationpractice.blogspot.com/#");
		
		// Locates the dropdown web element using its XPath and stores it in a WebElement variable
		WebElement selCountry = driver.findElement(By.xpath("//select[@id='country']"));
		
		// Creates a Select object which provides helper methods to interact with HTML <select> tags
		Select sel = new Select(selCountry);
		
		// --- Ways to select options (currently commented out in your snippet) ---
		
		// sel.selectByVisibleText("Japan"); // Selects based on the text displayed to the user
		// sel.selectByValue("germany");     // Selects based on the 'value' attribute of the <option> tag
		// sel.selectByIndex(8);            // Selects based on the numerical order (starts at 0)

/*		
		// --- Capturing and printing all options ---
		
		// Retrieves a list of all <option> elements within the dropdown
		List<WebElement> options = sel.getOptions();
		
		// Prints the total number of items found in the dropdown
		System.out.println(options.size());
		
		// Loops through each WebElement in the list using an enhanced for-loop
		for(WebElement allOption : options) {
			// Gets the visible text of the current option
			String dropdownTxt = allOption.getText();
			// Prints the text to the console
			System.out.println(dropdownTxt);
		}
*/
		
		// --- Selecting a dropdown option and verifying the result ---
		
		// The value we want to select
		String targetCountry = "France";
		
		// Commands the dropdown to select the option that shows "France"
		sel.selectByVisibleText(targetCountry);
		
		// Retrieves the option that is currently selected in the dropdown
		WebElement selectedCountrry = sel.getFirstSelectedOption();
		
		// Extracts the text from that currently selected option
		String selectedCountrryTxt = selectedCountrry.getText();
		
		// Compares the actual selected text with our target, ignoring case sensitivity
		if(selectedCountrryTxt.equalsIgnoreCase(targetCountry)) {
			// Prints success message if they match
			System.out.println("Success : " + targetCountry);
		}
		else {
			// Prints failure message if they do not match
			System.out.println("Fail to select ");
		}
		
	} 

} 