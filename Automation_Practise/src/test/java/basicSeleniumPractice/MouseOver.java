package basicSeleniumPractice;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseOver {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", ".\\Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		
		driver.get("https://www.spicejet.com/");
		
		////action class to mouseover
		Actions act = new Actions(driver);
		act.moveToElement(driver.findElement(By.xpath("//div[contains(text(),'Add-ons')]"))).build().perform();
		
		//Clicking on element after mouse over
		WebElement clkFF = driver.findElement(By.xpath("//div[contains(text(),'Friends and Family')]"));
		clkFF.click();
		
		Set<String> winHandles = driver.getWindowHandles();
		Iterator<String> it = winHandles.iterator();
		String parentWin = it.next();
		String childWin = it.next();
		
		driver.switchTo().window(childWin);
		String childWinTittle =driver.getTitle();
		System.out.println("Child Win Tittle: " + childWinTittle);
		driver.close();
		
		driver.switchTo().window(parentWin);
		String parentWinTittle =driver.getTitle();
		System.out.println("Parent Win Tittle: " + parentWinTittle);
		driver.quit();
		
		

	}

}
