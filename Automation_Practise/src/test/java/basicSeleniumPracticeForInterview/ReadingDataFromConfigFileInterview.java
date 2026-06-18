package basicSeleniumPracticeForInterview;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.Properties;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ReadingDataFromConfigFileInterview {

	
	public static Properties prop;
	public static void main(String[] args) throws IOException, InterruptedException {
		
		loadConfig();
		String url =getProperty("url");
		String browser =getProperty("browser");
		
		WebDriver driver;
		if(browser.equalsIgnoreCase("chrome")) {
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
		}
		else {
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
		}
	
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		
		WebElement popUpWin = driver.findElement(By.id("PopUp"));
		popUpWin.click();
		
		Set<String> windows = driver.getWindowHandles();
		Iterator<String> it = windows.iterator();
		String mainWin = it.next();
		String childWin1 = it.next();
		String childWin2 = it.next();
		
		driver.switchTo().window(childWin1);
		System.out.println("Child window tittle 1 : " + driver.getTitle());
		Thread.sleep(3000);
		driver.close();
		Thread.sleep(3000);
		
		driver.switchTo().window(childWin2);
		System.out.println("Child window tittle 2 : " + driver.getTitle());
		Thread.sleep(3000);
		driver.close();
		
		driver.switchTo().window(mainWin);
		System.out.println("Main window tittle : " + driver.getTitle());
		Thread.sleep(3000);
		driver.quit();
		
	}
	
	public static void loadConfig() throws IOException {
		FileInputStream fis = new FileInputStream(".\\config.properties");
		prop = new Properties();
		prop.load(fis);
	}
	public static String getProperty(String key) {
		
		return prop.getProperty(key);
	}

}
