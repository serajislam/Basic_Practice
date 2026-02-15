package basicSeleniumPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class KeysAction {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", ".\\Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		
		driver.get("https://testautomationpractice.blogspot.com/#");
		
		//Back Space using key
		WebElement nameInput = driver.findElement(By.xpath("//input[@id='name']"));
		nameInput.sendKeys("Satveek Islamm");
		
		Thread.sleep(2000);
		//BACK_SPACE
		nameInput.sendKeys(Keys.BACK_SPACE);
		
		//select all then BACK_SPACE
		Thread.sleep(2000);
		nameInput.sendKeys(Keys.CONTROL,"A",Keys.BACK_SPACE);
		
		//Copy paste
		Thread.sleep(2000);
		nameInput.sendKeys("Adeela Islam");
		Thread.sleep(2000);
		nameInput.sendKeys(Keys.CONTROL + "A");
		nameInput.sendKeys(Keys.CONTROL + "C");
		//target place to paste
		Thread.sleep(2000);
		WebElement targetToPaste = driver.findElement(By.xpath("//input[@id='email']"));
		targetToPaste.sendKeys(Keys.CONTROL + "V");
		
		
		// Move to another tab
		Thread.sleep(2000);
		targetToPaste.sendKeys(Keys.TAB);
		// using Enert in keyboard
		Thread.sleep(2000);
		WebElement phoneNo = driver.findElement(By.xpath("//input[@id='phone']"));		
		phoneNo.sendKeys("9123452309" + Keys.ENTER);
		Thread.sleep(2000);
		phoneNo.sendKeys(Keys.TAB);
		
		

	}

}
