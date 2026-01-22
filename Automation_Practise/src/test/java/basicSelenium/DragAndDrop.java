package basicSelenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", ".\\Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		
		driver.get("https://testautomationpractice.blogspot.com/#");
		
		//performing drag & drop
		WebElement drag = driver.findElement(By.xpath("//p[normalize-space()='Drag me to my target']"));
		WebElement drop = driver.findElement(By.xpath("//div[@id='droppable']"));
		
		Actions act = new Actions(driver);
		act.dragAndDrop(drag, drop).release().perform();
		
		//switching to 
		driver.switchTo().defaultContent();
		//performing some action after switching
		act.moveToElement(driver.findElement(By.xpath("//button[normalize-space()='Point Me']"))).build().perform();
		WebElement clkAftMouseOver = driver.findElement(By.xpath("//a[normalize-space()='Mobiles']"));
		System.out.println(clkAftMouseOver.getText());
		clkAftMouseOver.click();
		
		
		
		

	}

}
