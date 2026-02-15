package basicSeleniumPracticeForInterview;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class AlertInterview {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().window().maximize();
		
	
		driver.get("https://testautomationpractice.blogspot.com/");
	
/*
		WebElement simpleAlert = driver.findElement(By.id("alertBtn"));
		simpleAlert.click();
		Alert alt = driver.switchTo().alert();
		System.out.println(alt.getText());
		Thread.sleep(3000);
		alt.accept();
		

		WebElement conAlert = driver.findElement(By.id("confirmBtn"));
		conAlert.click();
		
		Alert alt = driver.switchTo().alert();
		System.out.println(alt.getText());
		Thread.sleep(3000);
		alt.accept();
		
*/
		
		WebElement promAlert = driver.findElement(By.id("promptBtn"));
		promAlert.click();
		Alert alt = driver.switchTo().alert();
		alt.sendKeys("Satveek");
		System.out.println(alt.getText());
		alt.accept();
		
		
		

	}

}
