package basicSeleniumPractice;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NewTabHandle {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", ".\\Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		
		driver.get("https://the-internet.herokuapp.com/");
		WebElement clkOnWin = driver.findElement(By.xpath("//a[normalize-space()='Multiple Windows']"));
		clkOnWin.click();
		
		WebElement clkHere = driver.findElement(By.xpath("//a[normalize-space()='Click Here']"));
		clkHere.click();
		
		//Getting window id by using Iterator
		Set<String> windows = driver.getWindowHandles();
		Iterator<String> it =windows.iterator();
		String parentWindow = it.next();
		String childWindow =it.next();
		
		//switching to child/new window
		driver.switchTo().window(childWindow);
		WebElement childWindowTxt = driver.findElement(By.xpath("//h3[normalize-space()='New Window']"));
		System.out.println("Text from child window: " + childWindowTxt.getText());
		String childWindowTittle = driver.getTitle();
		System.out.println("Child window Tittle: " + childWindowTittle);
		System.out.println("--------------------------------------------");
		
		//closing child window/ new tab
		driver.close();
		
		//switching to parent window
		driver.switchTo().window(parentWindow);
		System.out.println("Parent window Tittle: " + driver.getTitle());
		WebElement parentdWindowTxt = driver.findElement(By.xpath("//div[@id='content']"));
		System.out.println("Parent window text " + parentdWindowTxt.getText());
		driver.quit();
	}

}
