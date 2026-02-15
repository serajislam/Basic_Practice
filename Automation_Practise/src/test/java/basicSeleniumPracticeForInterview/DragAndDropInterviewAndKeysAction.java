package basicSeleniumPracticeForInterview;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DragAndDropInterviewAndKeysAction {

	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().window().maximize();
		
	
		driver.get("https://the-internet.herokuapp.com/context_menu");
		
		
		
/*	
        
		
		//drag and drop 
		WebElement drag = driver.findElement(By.id("draggable"));
		WebElement drop = driver.findElement(By.id("droppable"));
		
		Actions act = new Actions(driver);
		act.dragAndDrop(drag, drop).release().perform();
		

		//double click 
		 //driver.get("https://qa-practice.netlify.app/double-click");
		
		WebElement doubleClick= driver.findElement(By.id("double-click-btn"));
		
		Actions act = new Actions(driver);
		act.doubleClick(doubleClick).perform();
		
		WebElement doubleClickText= driver.findElement(By.id("double-click-result"));
		System.out.println(doubleClickText.getText());
		
		
		
		//copy paste
		WebElement copy = driver.findElement(By.id("field1"));
		copy.sendKeys(Keys.CONTROL + "A");
		Thread.sleep(2000);
		copy.sendKeys(Keys.CONTROL + "C");
		Thread.sleep(2000);
		
		WebElement paste = driver.findElement(By.id("field2"));
		paste.sendKeys(Keys.CONTROL + "V");
		
		
		//back space
		Thread.sleep(2000);
		paste.sendKeys(Keys.CONTROL + "A");
		paste.sendKeys(Keys.BACK_SPACE);
		

		
		//tab
		WebElement copy = driver.findElement(By.id("field1"));
		copy.sendKeys(Keys.CONTROL + "A");
	
		Thread.sleep(2000);
		copy.sendKeys(Keys.TAB);
		

		//using enter in keyboard
		
		WebElement paste = driver.findElement(By.id("field2"));
		paste.sendKeys("Hello" + Keys.ENTER);
		
*/
		// right click
		
		WebElement rightClk = driver.findElement(By.id("hot-spot"));
		Actions act = new Actions(driver);
		act.contextClick(rightClk).perform();
		
		

	}

}
