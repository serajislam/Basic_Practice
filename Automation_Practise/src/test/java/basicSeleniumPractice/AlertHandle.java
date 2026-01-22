package basicSeleniumPractice;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertHandle {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", ".\\Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		
		driver.get("https://testautomationpractice.blogspot.com/#");
/*		
		//simple alert
		WebElement simpleAlt = driver.findElement(By.xpath("//button[@id='alertBtn']"));
		simpleAlt.click();
		//handling alert
		Alert alt = driver.switchTo().alert();
		String altTxt = alt.getText();
		System.out.println(altTxt);
		alt.accept();
*/	
		
/*
		//confirmation alert
		WebElement confAlt = driver.findElement(By.xpath("//button[@id='confirmBtn']"));
		confAlt.click();
		//handling alert
		Alert alt = driver.switchTo().alert();
		System.out.println(alt.getText());
		alt.dismiss();
*/
		//prompt alert
		WebElement promptAlt = driver.findElement(By.xpath("//button[@id='promptBtn']"));
		promptAlt.click();
		//handling alert
		Alert alt = driver.switchTo().alert();		
		alt.sendKeys("Hello");	
		System.out.println(alt.getText());
		alt.accept();
		
		
		

	}

}
