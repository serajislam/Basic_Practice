package basicSeleniumPracticeForInterview;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MouseOverInterview {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		
		driver.get("https://www.spicejet.com/");
		
		WebElement travelPolicy= driver.findElement(By.xpath("//div[contains(text(),'Travel Policies')]"));
		Actions act = new Actions(driver);
		act.moveToElement(travelPolicy).build().perform();
		
		Thread.sleep(3000);
		WebElement passengerSupport= driver.findElement(By.xpath("//div[contains(text(),'Passenger Support')]"));
		passengerSupport.click();
		
		Set<String> windows =driver.getWindowHandles();
		Iterator<String> it =windows.iterator();
		String parentWin =it.next();
		String childWin = it.next();
		
		driver.switchTo().window(childWin);
		WebElement childWinText = driver.findElement(By.xpath("//h2[contains(text(),'Passenger Support')]"));
		System.out.println("Child window text: " + childWinText.getText());
		driver.close();
		
		driver.switchTo().window(parentWin);
		
		WebElement parentWinText = driver.findElement(By.xpath("//div[contains(text(),'Tailor-made For You')]"));
		
		System.out.println("Parent window text: " + parentWinText.getText());
	
	}

}
