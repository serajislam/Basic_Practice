package basicSeleniumPractice;

import java.io.File;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

public class RadioButton {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver", ".\\Drivers\\chromedriver.exe");

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--guest");
		WebDriver driver = new ChromeDriver(options);

		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().window().maximize();

		driver.get("https://automationtesting.co.uk/dropdown.html#");

		WebElement oneRadioBtn = driver.findElement(By.xpath("//label[normalize-space()='One']"));

		if (!oneRadioBtn.isSelected()) {
			System.out.println("One radio btn not selected");

			oneRadioBtn.click();
			System.out.println("One radio btn selected");

		} else {

			System.out.println("One radio btn  selected by default");
		}

		driver.quit();

	}

}
