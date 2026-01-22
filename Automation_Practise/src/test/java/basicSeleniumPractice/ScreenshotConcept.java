package basicSeleniumPractice;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenshotConcept {

	public static void main(String[] args) throws IOException {
		
		System.setProperty("webdriver.chrome.driver", ".\\Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));

		driver.get("https://mvnrepository.com/");
		
		//Taking screen shoot
		// Convert the 'driver' object into a 'TakesScreenshot' interface to enable capture capabilities
		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE); // Capture the screen and save it as a temporary file
		// Use the FileUtils utility to copy the temporary file to a permanent location in your project folders
		FileUtils.copyFile(src,  new File(".\\Screenshot\\homepage.png")); // Move the captured image to the specified path and filename
		
				
		
	}

}
