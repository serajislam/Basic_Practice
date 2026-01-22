package basicSeleniumPractice;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserNavigation {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", ".\\Drivers\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		driver.manage().window().maximize();
		
		driver.get("https://www.google.com/");
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		//System.out.println(driver.getPageSource());
		System.out.println("----------------------------");
		
		driver.get("https://www.wikipedia.org/");
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		//System.out.println(driver.getPageSource());
		
		System.out.println("----------------------------");
		driver.navigate().back();
		System.out.println("Going back to Google: " + driver.getTitle());
		
		System.out.println("----------------------------");
		driver.navigate().forward();
		System.out.println("Forwaing   to Wikipedia: " + driver.getTitle());
		
		System.out.println("----------------------------");
		driver.navigate().refresh();
		System.out.println("Refreshing to Wikipedia: " + driver.getTitle());
		System.out.println("----------------------------");
		
		driver.quit();
		
		

	}

}
