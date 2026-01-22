package basicSeleniumPracticeDemo;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Alert {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.edge.driver", ".\\Drivers\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().window().maximize();
		
		driver.get("https://testautomationpractice.blogspot.com/#");

/*
		//simple alert
		WebElement simpleAlert = driver.findElement(By.id("alertBtn"));
		simpleAlert.click();
		
		//Switch  to the alert
		org.openqa.selenium.Alert alt =  driver.switchTo().alert();				
		System.out.println(alt.getText());
		alt.accept();
*/
		
/*		// confirmation allert	
		WebElement conAlert = driver.findElement(By.id("confirmBtn"));
		conAlert.click();
		Thread.sleep(3000);
		//Switch  to the alert
		org.openqa.selenium.Alert alt = driver.switchTo().alert();
		System.out.println(alt.getText());
		//alt.accept();
		alt.dismiss();
*/		
		
		
		//prompt alert
		WebElement prompAlert = driver.findElement(By.id("promptBtn"));
		prompAlert.click();
		Thread.sleep(3000);
		
		//Switch  to the alert
		org.openqa.selenium.Alert alt = driver.switchTo().alert();
		alt.sendKeys("Satveek");
		System.out.println(alt.getText());
		alt.accept();
		
	}

}
