package basicSeleniumPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class IsDisplayed_Enaled_Selected {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.edge.driver", ".\\Drivers\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver();

		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().window().maximize();

		driver.get("https://www.facebook.com/r.php?entry_point=login");

		// isSelected
		WebElement genderRadioBtn = driver.findElement(By.xpath("(//input[@id='sex'])[1]"));
		genderRadioBtn.click();

		if (genderRadioBtn.isSelected()) {
			System.out.println("Radio button selected");
		} else {
			System.out.println("Radio button not selected");
		}

		// isDisplayed
		WebElement label = driver.findElement(By.xpath("//input[contains(@aria-label,'Mobile number or email')]"));
		if (label.isDisplayed()) {
			System.out.println("Label display");

			Thread.sleep(2000);

		} else {
			System.out.println("Label not display");
		}

		
		
		//isEnabled
		WebElement signUpBtn = driver.findElement(By.xpath("//button[@name='websubmit']"));
		if(signUpBtn.isEnabled()) {
			System.out.println("Sign up button enabled");
		}
		else {
			System.out.println("Sign up button disabled");
		}
		
		
		driver.quit();

	}

}
