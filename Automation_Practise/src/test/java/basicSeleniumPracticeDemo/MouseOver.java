package basicSeleniumPracticeDemo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseOver {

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
		//clicking on element after mouse over
		driver.findElement(By.xpath("//a[@data-testid='test-id-Visa Services']")).click();
		

	}

}
