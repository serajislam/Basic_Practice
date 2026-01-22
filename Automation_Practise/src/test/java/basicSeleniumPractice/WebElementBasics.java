package basicSeleniumPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

public class WebElementBasics {

	public static void main(String[] args) throws InterruptedException {

		// System.setProperty("webdriver.edge.driver", ".\\Drivers\\msedgedriver.exe");
		// WebDriver driver = new EdgeDriver();

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--guest");
		System.setProperty("webdriver.chrome.driver", ".\\Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver(options);
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().window().maximize();

		driver.get("https://the-internet.herokuapp.com/");

		WebElement clkOnFormAuthentication = driver
				.findElement(By.xpath("//a[normalize-space()='Form Authentication']"));
		clkOnFormAuthentication.click();
		Thread.sleep(1000);

		WebElement userNameField = driver.findElement(By.name("username"));
		userNameField.sendKeys("Hello");
		Thread.sleep(1000);

		WebElement clearuserNameField = driver.findElement(By.xpath("//input[@id='username']"));
		clearuserNameField.clear();
		Thread.sleep(2000);

		WebElement enterUserName = driver.findElement(By.xpath("//input[@id='username']"));
		enterUserName.sendKeys("tomsmith");
		Thread.sleep(1000);

		WebElement pwdField = driver.findElement(By.id("password"));
		pwdField.sendKeys("SuperSecretPassword!");
		System.out.println(pwdField.getAttribute("value"));
		Thread.sleep(1000);

		WebElement loginBTN = driver.findElement(By.xpath("//button[@type='submit']"));
		System.out.println(loginBTN.getAttribute("type"));
		loginBTN.click();
		Thread.sleep(1000);

		WebElement getText = driver.findElement(By.xpath("//h2[normalize-space()='Secure Area']"));
		System.out.println(getText.getText());
		Thread.sleep(1000);

		WebElement logoutBTN = driver.findElement(By.xpath("//a[@class='button secondary radius']"));
		logoutBTN.click();
		Thread.sleep(1000);

		driver.quit();

	}

}
