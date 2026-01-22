package basicSeleniumPracticeDemo;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class NewWindow {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.edge.driver", ".\\Drivers\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().window().maximize();
		
		driver.get("https://www.spicejet.com/");
		
		//handling mouseover
		WebElement mouseOver = driver.findElement(By.xpath("//div[contains(text(),'Add-ons')]"));
		Actions act = new Actions(driver);
		act.moveToElement(mouseOver).build().perform();
		
		Thread.sleep(5000);
		//clicking on element after mouse over. once click open new window/tab
		driver.findElement(By.xpath("//a[@data-testid='test-id-Visa Services']")).click();
		
		//handling new tab/window
		Set<String> windows = driver.getWindowHandles();
		Iterator<String> it= windows.iterator();
		String parentWin = it.next();
		String childWin = it.next();
		
		//switching to new tab/window
		driver.switchTo().window(childWin);
		//performing some action in new tab/ window
		WebElement childWinTxt = driver.findElement(By.xpath("//div[contains(text(), 'Your favourite international destinations')]"));
		System.out.println(childWinTxt.getText());
		//closing child window
		driver.close();
		
		System.out.println("-----------------------");
		
		//switching to parent window
		driver.switchTo().window(parentWin);
		System.out.println(driver.getTitle());
		
		driver.quit();
		
		
	}

}
