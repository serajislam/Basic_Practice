package basicSeleniumPractice;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClick {

	public static void main(String[] args) {
		
		
		System.setProperty("webdriver.chrome.driver", ".\\Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		
		driver.get("https://the-internet.herokuapp.com/");
		WebElement clkContextMenu=driver.findElement(By.xpath("//a[normalize-space()='Context Menu']"));
		clkContextMenu.click();
		
		//right clicking on element
		WebElement rightClk=driver.findElement(By.xpath("//div[@id='hot-spot']"));
		
		//Actions class to handle right click
		Actions act = new Actions(driver);
		act.contextClick(rightClk).build().perform();
		
		//Alert class to hanlde javascript Alert		
		Alert alt = driver.switchTo().alert();
		String altTxt = alt.getText();
		System.out.println(altTxt);
		alt.accept();
		driver.close();

	}

}
