package basicSelenium;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class NewTabHandle {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", ".\\Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		
		driver.get("https://www.spicejet.com/");
		
		//action class to mouseover
		Actions act = new Actions(driver);
		act.moveToElement(driver.findElement(By.xpath("//div[contains(text(),'Add-ons')]"))).build().perform();
		//Clicking on element after mouse over
		WebElement clkOnSpiceFlex = driver.findElement(By.xpath("//div[@class='css-76zvg2 r-homxoj r-ubezar'][normalize-space()='Taxi']"));
		clkOnSpiceFlex.click();
		System.out.println(clkOnSpiceFlex.getText());
		
		//Getting window id by using Iterator
		Set<String> winIDS = driver.getWindowHandles();
		Iterator<String> it =winIDS.iterator();
		String parentWin = it.next();
		String childWin = it.next();
		
		//switching to child/new window
		driver.switchTo().window(childWin);
        System.out.println("New/child window page title :" + driver.getTitle());
		
		//performing some action on child/new window
        WebElement childWinTxt = driver.findElement(By.xpath("//label[normalize-space()='Airport To Home']"));
        System.out.println(childWinTxt.getText());
        childWinTxt.click();
        
        //closing child window/ new tab
        driver.close();
        
      //switching to parent window
        driver.switchTo().window(parentWin);
      //performing some action on parent window
        driver.findElement(By.xpath("//div[contains(text(),'Login')]")).click();
        
        Thread.sleep(3000);
        driver.findElement(By.xpath("(//*[name()='path'])[24]")).click();
        
        
        
        
	}

}
